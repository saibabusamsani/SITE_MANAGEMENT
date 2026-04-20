package com.leadwinner.gpms_upsida.singleLiveEvent;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import java.util.concurrent.atomic.AtomicBoolean;

public class SingleLiveEvent<T> extends MutableLiveData<T> {

    private final AtomicBoolean isPending = new AtomicBoolean(false);

    @Override
    public void observe(@NonNull LifecycleOwner owner, @NonNull Observer<? super T> observer) {
        super.observe(owner, event -> {
            if (isPending.compareAndSet(true, false)) {
                observer.onChanged(event);
            }
        });
    }

    @MainThread
    @Override
    public void setValue(T value) {
        isPending.set(true);
        super.setValue(value);
    }

    @MainThread
    @Override
    public void postValue(T value) {
        isPending.set(true);
        super.postValue(value);
    }

    @MainThread
    public void call() {
        setValue(null);
    }
}
