package com.crumbsandchaos.store;

import com.crumbsandchaos.user.CurrentUser;
import com.crumbsandchaos.web.NotFoundException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Small page to manage the list of stores. */
@Controller
@RequestMapping("/stores")
public class StoreController {

    private final StoreRepository stores;

    public StoreController(StoreRepository stores) {
        this.stores = stores;
    }

    @GetMapping
    public String list(@AuthenticationPrincipal CurrentUser me, Model model) {
        model.addAttribute("stores", stores.findByUserIdOrderByNameAsc(me.getId()));
        return "stores/list";
    }

    @PostMapping
    public String add(@AuthenticationPrincipal CurrentUser me, @RequestParam String name,
                      @RequestParam(required = false) String notes, RedirectAttributes redirect) {
        String clean = name == null ? "" : name.trim();
        if (clean.isEmpty() || clean.length() > 100) {
            redirect.addFlashAttribute("error", "Store name must be between 1 and 100 characters.");
        } else if (stores.existsByUserIdAndNameIgnoreCase(me.getId(), clean)) {
            redirect.addFlashAttribute("error", "You already have a store called " + clean + ".");
        } else {
            Store store = new Store();
            store.setUserId(me.getId());
            store.setName(clean);
            store.setNotes(StringUtils.hasText(notes) ? notes.trim() : null);
            stores.save(store);
            redirect.addFlashAttribute("message", "Store " + clean + " added.");
        }
        return "redirect:/stores";
    }

    @PostMapping("/{id}/delete")
    public String delete(@AuthenticationPrincipal CurrentUser me, @PathVariable Long id, RedirectAttributes redirect) {
        Store store = stores.findByIdAndUserId(id, me.getId()).orElseThrow(NotFoundException::new);
        stores.delete(store);
        redirect.addFlashAttribute("message", "Store " + store.getName() + " deleted.");
        return "redirect:/stores";
    }
}
