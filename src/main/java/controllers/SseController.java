package controllers;

import observer.AllBooksSubject;
import observer.SseObserver;
import model.ApiBook;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class SseController {

    private final AllBooksSubject subject;

    public SseController(AllBooksSubject subject) {
        this.subject = subject;
    }

    @GetMapping("/books/stream")
    public SseEmitter stream() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        SseObserver observer = new SseObserver(emitter);

        subject.addObserver(observer);

        emitter.onCompletion(() -> subject.removeObserver(observer));
        emitter.onTimeout(() -> subject.removeObserver(observer));

        return emitter;
    }
}
