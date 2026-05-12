package com.raithavarta.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/raithavarta/app/viewmodel/TipsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/raithavarta/app/repository/TipRepository;", "(Lcom/raithavarta/app/repository/TipRepository;)V", "savedTips", "Landroidx/lifecycle/LiveData;", "", "Lcom/raithavarta/app/model/FarmingTip;", "getSavedTips", "()Landroidx/lifecycle/LiveData;", "selectedCategory", "Landroidx/lifecycle/MutableLiveData;", "Lcom/raithavarta/app/model/CropCategory;", "kotlin.jvm.PlatformType", "tips", "getTips", "filter", "", "category", "like", "Lkotlinx/coroutines/Job;", "tip", "save", "viewed", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class TipsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.app.repository.TipRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.raithavarta.app.model.CropCategory> selectedCategory = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.raithavarta.app.model.FarmingTip>> tips = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.raithavarta.app.model.FarmingTip>> savedTips = null;
    
    @javax.inject.Inject()
    public TipsViewModel(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.repository.TipRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.raithavarta.app.model.FarmingTip>> getTips() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.raithavarta.app.model.FarmingTip>> getSavedTips() {
        return null;
    }
    
    public final void filter(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.CropCategory category) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job save(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job like(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job viewed(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip) {
        return null;
    }
}