package todoapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import todoapp.service.TodoService;

@Controller
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}

	@GetMapping("/")
	public String showTodos(Model model) {
		model.addAttribute("todos", todoService.findAll());
		return "index";
	}

	@PostMapping("/todos")
	public String addTodo(@RequestParam String title, Model model) {
		String trimmedTitle = title.trim();
		if (trimmedTitle.isEmpty()) {
			model.addAttribute("error", "Todoを入力してください。");
			return showTodos(model);
		}

		todoService.add(trimmedTitle);
		return "redirect:/";
	}
}
