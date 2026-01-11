package com.contestpredictor.android.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/**
 * Factory for creating ViewModels with Application context
 */
public class RatingViewModelFactory implements ViewModelProvider.Factory {
    
    private final Application application;
    
    public RatingViewModelFactory(Application application) {
        this.application = application;
    }
    
    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(RatingViewModel.class)) {
            return (T) new RatingViewModel(application);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
