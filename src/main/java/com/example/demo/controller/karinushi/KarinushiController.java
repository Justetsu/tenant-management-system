package com.example.demo.controller.karinushi;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.karinushi.Karinushi;
import com.example.demo.service.karinushi.KarinushiService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class KarinushiController {
	
	private final KarinushiService karinushiService;
	
	@GetMapping("/ichiranKarinushi")
	public String showIchiran(@RequestParam Map<String,String> q, Model model) {
	    model.addAttribute("totalCount", karinushiService.countAll());
	    model.addAttribute("kokusekiOptions", karinushiService.findDistinctKokuseki());

	    String name = q.getOrDefault("karinushimei", "");
	    String kokuseki = q.getOrDefault("kokuseki", "");
	    String jusyo = q.getOrDefault("jusyo", "");
	    String kinmusaki = q.getOrDefault("kinmusaki", "");
	    Integer seibetu = null;
	    if (q.containsKey("seibetu") && !q.get("seibetu").isBlank()) {
	        seibetu = Integer.valueOf(q.get("seibetu"));
	    }

	    boolean noFilter =
	        (name.isBlank() && kokuseki.isBlank() && jusyo.isBlank() && kinmusaki.isBlank() && seibetu == null);

	    model.addAttribute(
	        "karinushiList",
	        noFilter
	            ? karinushiService.findAllWithAge()
	            : karinushiService.findAllWithAgeAndFilters(name, seibetu, kokuseki, jusyo, kinmusaki)
	    );

	    return "view/karinushi/ichiranKarinushi";
	}
	
	@GetMapping("/karinushi/shinki")
	public String showShinki(Model model) {
		model.addAttribute("karinushi", new Karinushi());
		return "view/karinushi/shinkiKarinushi";
		
		
	}

	
	
	@PostMapping("/karinushi/shinki")
	@Transactional
	public String createShinki(@ModelAttribute("karinushi") @Validated Karinushi form,
	                           org.springframework.validation.BindingResult bindingResult) {
	    if (bindingResult.hasErrors()) {
	        bindingResult.getAllErrors()
	                     .forEach(e -> System.out.println("VALIDATION >> " + e));
	        return "view/karinushi/shinkiKarinushi";
	    }
	    int rows = karinushiService.insertSelective(form);
	    System.out.println("INSERT rows=" + rows);
	    return "redirect:/ichiranKarinushi";
	}
	
	
	@PostMapping("/karinushi/delete/{id}")
	public String delete(@PathVariable Integer id, RedirectAttributes ra) {
	    karinushiService.deleteById(id);
	    ra.addFlashAttribute("msg", "削除しました");
	    return "redirect:/ichiranKarinushi";
	}

	
	// 編集フォーム表示（ID はクエリパラメータ）
	@GetMapping("/karinushi/edit")
	public String editForm(@RequestParam Integer id, Model model, RedirectAttributes ra) {
	    Karinushi k = karinushiService.findById(id);
	    if (k == null) {
	        ra.addFlashAttribute("error", "対象が見つかりません。");
	        return "redirect:/ichiranKarinushi";
	    }
	    model.addAttribute("karinushi", k);
	    model.addAttribute("kokusekiOptions", karinushiService.findDistinctKokuseki());
	    model.addAttribute("mode", "edit");
	    return "view/karinushi/koushinKarinushi";
	}

	// 更新実行（PathVariable不要。フォームに hidden でIDを持たせる）
	@PostMapping("/karinushi/edit")
	public String update(@Validated @ModelAttribute("karinushi") Karinushi form,
	                     BindingResult binding, Model model, RedirectAttributes ra) {
	    if (binding.hasErrors()) {
	        model.addAttribute("kokusekiOptions", karinushiService.findDistinctKokuseki());
	        model.addAttribute("mode", "edit");
	        return "view/karinushi/koushinKarinushi";
	    }
	    int rows = karinushiService.updateSelective(form); // form.getKarinushiId() を使用
	    ra.addFlashAttribute("toast", rows > 0 ? "更新しました。" : "更新対象が見つかりません。");
	    return "redirect:/ichiranKarinushi";
	}


}