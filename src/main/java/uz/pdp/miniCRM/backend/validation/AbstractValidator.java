package uz.pdp.miniCRM.backend.validation;

public abstract class AbstractValidator<T> implements Validator<T> {

    private AbstractValidator<T> next;

    public AbstractValidator<T> linkWith(AbstractValidator<T> next) {
        this.next = next;
        return next;
    }

    @Override
    public void validate(T dto) {
        check(dto);
        if(next != null){
            next.validate(dto);
        }
    }

    protected abstract void check(T dto);

}
