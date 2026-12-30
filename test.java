@Service
public class  A {
    private final B b;
//    через конструктор
    public A(B b){
        this.b = b
    }
    public void print() {
        b.print();
    }
}

@Service
public class  A {
    private final B b;
    //    через сеттер (опциональная зависимость)
    @Autowired(required = false)
    public void setB(B b){
        this.b = b
    }
    public void print() {
        b.print();
    }
}

@Service
public class  A {
    // через поле
    @Autowired
    private B b;

    public void print() {
        b.print();
    }
}

public class B{
    public void print() {
        print(hello);
    }
}