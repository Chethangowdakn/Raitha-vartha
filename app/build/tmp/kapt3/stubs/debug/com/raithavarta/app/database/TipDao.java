package com.raithavarta.app.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0007H\'J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0007H\'J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0007H\'J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0004H\u00a7@\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006\u0018"}, d2 = {"Lcom/raithavarta/app/database/TipDao;", "", "allStoredTips", "", "Lcom/raithavarta/app/database/TipEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "favoriteTips", "Lkotlinx/coroutines/flow/Flow;", "recentlyViewedTips", "savedTips", "setLiked", "", "tipId", "", "liked", "", "timestamp", "", "(IZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSaved", "saved", "upsertTip", "tip", "(Lcom/raithavarta/app/database/TipEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface TipDao {
    
    @androidx.room.Query(value = "SELECT * FROM tips WHERE isSaved = 1 ORDER BY viewedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.database.TipEntity>> savedTips();
    
    @androidx.room.Query(value = "SELECT * FROM tips WHERE isLiked = 1 ORDER BY viewedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.database.TipEntity>> favoriteTips();
    
    @androidx.room.Query(value = "SELECT * FROM tips ORDER BY viewedAt DESC LIMIT 20")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.raithavarta.app.database.TipEntity>> recentlyViewedTips();
    
    @androidx.room.Query(value = "SELECT * FROM tips")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object allStoredTips(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.raithavarta.app.database.TipEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertTip(@org.jetbrains.annotations.NotNull()
    com.raithavarta.app.database.TipEntity tip, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE tips SET isSaved = :saved, viewedAt = :timestamp WHERE id = :tipId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object setSaved(int tipId, boolean saved, long timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE tips SET isLiked = :liked, viewedAt = :timestamp WHERE id = :tipId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object setLiked(int tipId, boolean liked, long timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}