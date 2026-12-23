package todoapp.service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

	private final List<String> todos = new CopyOnWriteArrayList<>();

	public void add(String title) {
		todos.add(title);
	}

	public List<String> findAll() {
		return List.copyOf(todos);
	}
}
