package com.example.madhumarga.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001aJ\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t0\b2\u0006\u0010\u001c\u001a\u00020\u0019J\u0019\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0019H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0015J\u0019\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0015R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006!"}, d2 = {"Lcom/example/madhumarga/data/repository/HiveRepository;", "", "hiveDao", "Lcom/example/madhumarga/data/database/HiveDao;", "honeyRecordDao", "Lcom/example/madhumarga/data/database/HoneyRecordDao;", "(Lcom/example/madhumarga/data/database/HiveDao;Lcom/example/madhumarga/data/database/HoneyRecordDao;)V", "allHives", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/madhumarga/data/model/Hive;", "getAllHives", "()Lkotlinx/coroutines/flow/Flow;", "addHoneyRecord", "", "record", "Lcom/example/madhumarga/data/model/HoneyRecord;", "(Lcom/example/madhumarga/data/model/HoneyRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHive", "", "hive", "(Lcom/example/madhumarga/data/model/Hive;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHoneyRecord", "getHiveById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHoneyRecords", "hiveId", "getTotalHoney", "", "insertHive", "updateHive", "app_debug"})
public final class HiveRepository {
    @org.jetbrains.annotations.NotNull
    private final com.example.madhumarga.data.database.HiveDao hiveDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.madhumarga.data.database.HoneyRecordDao honeyRecordDao = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.madhumarga.data.model.Hive>> allHives = null;
    
    public HiveRepository(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.database.HiveDao hiveDao, @org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.database.HoneyRecordDao honeyRecordDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.madhumarga.data.model.Hive>> getAllHives() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getHiveById(int id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.madhumarga.data.model.Hive> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object insertHive(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.Hive hive, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updateHive(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.Hive hive, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteHive(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.Hive hive, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.madhumarga.data.model.HoneyRecord>> getHoneyRecords(int hiveId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getTotalHoney(int hiveId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addHoneyRecord(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.HoneyRecord record, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteHoneyRecord(@org.jetbrains.annotations.NotNull
    com.example.madhumarga.data.model.HoneyRecord record, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}