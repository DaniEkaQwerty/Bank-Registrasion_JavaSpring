package com.example.midtermx.controller;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.midtermx.model.Nasabah;
import com.example.midtermx.service.RekeningService;

import jakarta.servlet.http.HttpSession;

@Controller
public class RekeningController {

    @Autowired
    private RekeningService rekeningService;

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String generateCaptcha() {
        Random random = new Random();
        StringBuilder captcha = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            int index = random.nextInt(CHARACTERS.length());
            captcha.append(CHARACTERS.charAt(index));
        }

        return captcha.toString();
    }

    @GetMapping("/")
    public String form(Model model, HttpSession session) {

        String captcha = generateCaptcha();

        session.setAttribute("captcha", captcha); // selalu generate baru saat reload
        model.addAttribute("captchaText", captcha);

        model.addAttribute("nasabah", new Nasabah());

        return "form";
    }

    @GetMapping("/result")
    public String res(Model model) {

        model.addAttribute("listNasabah", rekeningService.getSemuaNasabah());
        model.addAttribute("antrian", rekeningService.getAntrian());

        return "result";
    }

    @PostMapping("/submit")
    public String submit(
            @ModelAttribute Nasabah nasabah,
            Model model,
            @RequestParam("captchaInput") String captchaInput,
            HttpSession session) {

        String jawaban = (String) session.getAttribute("captcha");

        System.out.println("Session captcha: " + jawaban);
        System.out.println("User input: " + captchaInput);

        // cek captcha
        if (jawaban == null || !jawaban.equalsIgnoreCase(captchaInput)) {

            String captchaBaru = generateCaptcha();
            session.setAttribute("captcha", captchaBaru);

            model.addAttribute("captchaText", captchaBaru);
            model.addAttribute("error", "Captcha salah!");
            model.addAttribute("nasabah", nasabah);

            return "form";
        }

        // cek setoran awal
        String error = rekeningService.cekSetoranAwal(nasabah);

        if (error != null) {

            model.addAttribute("captchaText", jawaban);
            model.addAttribute("error", error);
            model.addAttribute("nasabah", nasabah);

            return "form";
        }

        // simpan nasabah
        rekeningService.tambahNasabah(nasabah);

        int antrian = rekeningService.tambahAntrian();

        model.addAttribute("listNasabah", rekeningService.getSemuaNasabah());
        model.addAttribute("antrian", antrian);

        return "result";
    }
}
