package com.crumbsandchaos.family;

import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Family page: add, edit and remove family members. */
@Controller
@RequestMapping("/family")
public class FamilyController {

    private final FamilyMemberRepository members;

    public FamilyController(FamilyMemberRepository members) {
        this.members = members;
    }

    @GetMapping
    public String list(@AuthenticationPrincipal CurrentUser me, Model model) {
        model.addAttribute("members", members.findByUserIdOrderByMemberTypeAscNameAsc(me.getId()));
        return "family/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        return showForm(model, new FamilyMemberForm(), null);
    }

    @GetMapping("/{id}/edit")
    public String editForm(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, Model model) {
        return showForm(model, FamilyMemberForm.from(find(me, id)), id);
    }

    @PostMapping
    public String create(@AuthenticationPrincipal CurrentUser me, @Valid @ModelAttribute("form") FamilyMemberForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return showForm(model, form, null);
        }
        FamilyMember member = new FamilyMember();
        member.setUserId(me.getId());
        apply(form, member);
        members.save(member);
        redirect.addFlashAttribute("message", member.getName() + " added to the family.");
        return "redirect:/family";
    }

    @PostMapping("/{id}")
    public String update(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id,
                         @Valid @ModelAttribute("form") FamilyMemberForm form, BindingResult result, Model model,
                         RedirectAttributes redirect) {
        FamilyMember member = find(me, id);
        if (result.hasErrors()) {
            return showForm(model, form, id);
        }
        apply(form, member);
        members.save(member);
        redirect.addFlashAttribute("message", member.getName() + " saved.");
        return "redirect:/family";
    }

    @PostMapping("/{id}/delete")
    public String delete(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, RedirectAttributes redirect) {
        FamilyMember member = find(me, id);
        members.delete(member);
        redirect.addFlashAttribute("message", member.getName() + " removed, together with their calendar entries.");
        return "redirect:/family";
    }

    private FamilyMember find(CurrentUser me, Long id) {
        return members.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
    }

    private String showForm(Model model, FamilyMemberForm form, Long id) {
        model.addAttribute("form", form);
        model.addAttribute("memberId", id);
        model.addAttribute("types", MemberType.values());
        return "family/form";
    }

    private void apply(FamilyMemberForm form, FamilyMember member) {
        member.setName(form.getName().trim());
        member.setMemberType(form.getMemberType());
        member.setBirthDate(form.getBirthDate());
        member.setNotes(StringUtils.hasText(form.getNotes()) ? form.getNotes().trim() : null);
    }
}
