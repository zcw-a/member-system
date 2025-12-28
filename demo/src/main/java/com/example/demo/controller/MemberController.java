package com.example.demo.controller;

import com.example.demo.entity.MemberInfo;
import com.example.demo.service.MemberInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberInfoService memberInfoService;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("members", memberInfoService.findAll());
        return "member/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("member", new MemberInfo());
        return "member/add";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute MemberInfo member) {
        memberInfoService.save(member);
        return "redirect:/member/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        MemberInfo member = memberInfoService.findById(id);
        model.addAttribute("member", member);
        return "member/edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute MemberInfo member) {
        memberInfoService.update(member);
        return "redirect:/member/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        memberInfoService.deleteById(id);
        return "redirect:/member/list";
    }
}