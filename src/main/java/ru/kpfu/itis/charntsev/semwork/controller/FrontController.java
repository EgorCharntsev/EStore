package ru.kpfu.itis.charntsev.semwork.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kpfu.itis.charntsev.semwork.dto.AdvertisementDto;
import ru.kpfu.itis.charntsev.semwork.dto.SignUpForm;
import ru.kpfu.itis.charntsev.semwork.mapper.UserMapper;
import ru.kpfu.itis.charntsev.semwork.model.User;
import ru.kpfu.itis.charntsev.semwork.repository.AdvertisementRepository;
import ru.kpfu.itis.charntsev.semwork.repository.UserRepository;
import ru.kpfu.itis.charntsev.semwork.service.AdvertisementService;
import ru.kpfu.itis.charntsev.semwork.service.impl.UserServiceImpl;

import java.security.Principal;
import java.util.Optional;
import java.util.Set;

@Controller
@RequiredArgsConstructor
@Slf4j
public class FrontController {
    private final UserServiceImpl userService;
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final AdvertisementRepository advertisementRepository;
    private final AdvertisementService advertisementService;

    @GetMapping("/pages/sign_in")
    public String signIn() {
        return "pages/sign_in";
    }

    @GetMapping("/")
    public String redirect() {
        return "redirect:/pages/home";
    }

    @PostMapping("/pages/sign_in")
    public String signIn(String str) {

        return "pages/home";
    }

    @GetMapping("/pages/sign_up")
    public String signUp() {
        return "/pages/sign_up";
    }

    @PostMapping("/pages/sign_up")
    public String signUp(SignUpForm signUpForm) {
        userService.save(userMapper.fromFormToDto(signUpForm));
        return "redirect:/pages/sign_in";
    }

    @GetMapping("/pages/home")
    public String home(Model model) {
        Set<AdvertisementDto> advertisements = advertisementService.findAll();
        model.addAttribute("advertisements", advertisements);
        return "/pages/home";
    }

    @GetMapping("/pages/profile")
    public String profile(Model model, Principal userDetails) {
        Optional<User> userOptional = userRepository.findByNickname(userDetails.getName());
        User user = userOptional.orElse(null);
        model.addAttribute("user", user);
        return "/pages/profile";
    }

    @PostMapping ("/pages/profile")
    public String profile2(Model model, Principal userDetails) {
        return profile(model, userDetails);
    }

    @GetMapping("/pages/advertisements")
    public String posts(Model model) {
        Set<AdvertisementDto> advertisements = advertisementService.findAll();
        model.addAttribute("advertisements", advertisements);
        return "/pages/advertisements";
    }

    @PostMapping("/pages/advertisements")
    public String posts(@RequestParam Long advertisementId) {
        advertisementService.delete(advertisementId);
        return "/pages/advertisements";
    }

    @GetMapping("/pages/post_info/id=")
    public String info(AdvertisementDto advertisementDto) {
        return "pages/post_info/id=" + advertisementDto.getId();
    }

    @GetMapping("/pages/edit_profile")
    public String edit() {
        return "/pages/edit_profile";
    }

    @GetMapping("/pages/create_advertisement")
    public String create() {
        return "/pages/create_advertisement";
    }

    @PostMapping("/pages/create_advertisement")
    public String create(
            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String price,
            @RequestParam String text
    ) {
        AdvertisementDto advertisement = AdvertisementDto.builder()
                .title(title)
                .description(description)
                .price(Double.parseDouble(price))
                .text(text)
                .build();

        advertisementService.save(advertisement);
        return "/pages/home";
    }

}
