package com.raithavarta.app.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/raithavarta/app/repository/TipRepository;", "", "tipDao", "Lcom/raithavarta/app/database/TipDao;", "(Lcom/raithavarta/app/database/TipDao;)V", "favoriteTips", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/raithavarta/app/model/FarmingTip;", "getFavoriteTips", "()Lkotlinx/coroutines/flow/Flow;", "recentTips", "getRecentTips", "savedTips", "getSavedTips", "markViewed", "", "tip", "(Lcom/raithavarta/app/model/FarmingTip;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTip", "tips", "category", "Lcom/raithavarta/app/model/CropCategory;", "toggleLike", "app_debug"})
public final class TipRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.raithavarta.app.database.TipDao tipDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> savedTips = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> favoriteTips = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> recentTips = null;
    
    @javax.inject.Inject()
    public TipRepository(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.database.TipDao tipDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> getSavedTips() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> getFavoriteTips() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> getRecentTips() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.model.FarmingTip>> tips(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.CropCategory category) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveTip(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object toggleLike(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markViewed(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.model.FarmingTip tip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}