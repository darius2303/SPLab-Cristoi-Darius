import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ClientComponent {

    private final TransientComponent transientComponent;
    private final SingletonComponent singletonComponent;

    @Autowired
    public ClientComponent(TransientComponent tc, SingletonComponent sc) {
        this.transientComponent = tc;
        this.singletonComponent = sc;

        System.out.println("ClientComponent::ClientComponent = " + this);
        System.out.println("  o SingletonComponent = " + sc);
        System.out.println("  o TransientComponent = " + tc);
    }

    public void operation() {
        System.out.println("ClientComponent::operation() on " + this);
        System.out.println("  o SingletonComponent = " + singletonComponent);
        System.out.println("  o TransientComponent = " + transientComponent);
    }
}
