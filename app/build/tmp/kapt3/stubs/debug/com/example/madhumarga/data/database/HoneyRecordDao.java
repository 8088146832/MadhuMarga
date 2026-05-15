package com.example.madhumarga.data.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\f2\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2 = {"Lcom/example/madhumarga/data/database/HoneyRecordDao;", "", "deleteAllForHive", "", "hiveId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecord", "record", "Lcom/example/madhumarga/data/model/HoneyRecord;", "(Lcom/example/madhumarga/data/model/HoneyRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecordsForHive", "Lkotlinx/coroutines/flow/Flow;", "", "getTotalHoneyForHive", "", "insertRecord", "", "app_debug"})
@androidx.room.Dao
public abstract interface HoneyRecordDao {
    
    @androidx.room.Query(value = "SELECT * FROM honey_records WHERE hiveId = :hiveId ORDER BY recordedAt DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.madhumarga.data.model.HoneyRecord>> getRecordsForHive(int hiveId);
    
    @androidx.room.Query(value = "SELECT SUM(amountKg) FROM honey_records WHERE hiveId = :hiveId")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getTotalHoneyForHive(int hiveId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertRecord(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.HoneyRecord record, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteRecord(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.HoneyRecord record, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM honey_records WHERE hiveId = :hiveId")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteAllForHive(int hiveId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}