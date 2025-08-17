package uz.pdp.miniCRM.backend.validation;

public interface Validator<T> {
    void validate(T dto);
}
