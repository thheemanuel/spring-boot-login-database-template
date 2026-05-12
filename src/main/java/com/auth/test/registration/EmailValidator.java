package com.auth.test.registration;

import java.util.function.Predicate;

import org.springframework.stereotype.Service;

@Service
public class EmailValidator implements Predicate {

    @Override
    public boolean test(Object t) {
        return true;
    }

}
