package observer;

import model.ApiBook;
import org.springframework.stereotype.Component;

@Component
public class AllBooksSubject extends Subject<ApiBook> {

    public void newBook(ApiBook book) {
        notifyObservers(book);
    }
}
