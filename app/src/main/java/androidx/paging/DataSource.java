package androidx.paging;

import androidx.arch.core.util.Function;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 #*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0006$#%&'(B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0001H ¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH @ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0011JE\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\u0012*\u00020\u00012\u001e\u0010\u0005\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u001a8\u0010X\u0090D¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001cR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u001e8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u001a8\u0010X\u0091D¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u001a\u0010\"\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\n\u0010!\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/DataSource;", "", "Key", "Value", "Landroidx/paging/DataSource$KeyType;", "p0", "<init>", "(Landroidx/paging/DataSource$KeyType;)V", "Landroidx/paging/DataSource$InvalidatedCallback;", "", "IsEnabledMessage", "(Landroidx/paging/DataSource$InvalidatedCallback;)V", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()V", "Landroidx/paging/DataSource$Params;", "Landroidx/paging/DataSource$BaseResult;", "(Landroidx/paging/DataSource$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ToValue", "Landroidx/arch/core/util/Function;", "", "ColorUtilsCompanion", "(Landroidx/arch/core/util/Function;)Landroidx/paging/DataSource;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "Z", "()Z", "FlutterError", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroidx/paging/DataSource$KeyType;", "()Landroidx/paging/DataSource$KeyType;", "ToggleMessageCompanion", "Companion", "BaseResult", "Factory", "InvalidatedCallback", "KeyType", "Params"}, k = 1, mv = {1, 4, 2})
public abstract class DataSource<Key, Value> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicBoolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final KeyType ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;
    private final CopyOnWriteArrayList<InvalidatedCallback> IsEnabledMessageCompanion;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/paging/DataSource$Factory;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/DataSource;", "IsEnabledMessageCompanion", "()Landroidx/paging/DataSource;"}, k = 1, mv = {1, 4, 2})
    public static abstract class Factory<Key, Value> {
        public abstract DataSource<Key, Value> IsEnabledMessageCompanion();
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/DataSource$InvalidatedCallback;", "", "", "IsEnabledMessage", "()V"}, k = 1, mv = {1, 4, 2})
    public interface InvalidatedCallback {
        void IsEnabledMessage();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Landroidx/paging/DataSource$KeyType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public enum KeyType {
        POSITIONAL,
        PAGE_KEYED,
        ITEM_KEYED
    }

    public abstract Key IsEnabledMessage(Value p0);

    public abstract Object IsEnabledMessageCompanion(Params<Key> params, Continuation<? super BaseResult<Value>> continuation);

    public DataSource(KeyType keyType) {
        Intrinsics.checkNotNullParameter(keyType, "");
        this.ToggleMessageCompanion = keyType;
        this.IsEnabledMessageCompanion = new CopyOnWriteArrayList<>();
        this.ColorUtils = new AtomicBoolean(false);
        this.IsEnabledMessage = true;
        this.ColorUtilsCompanion = true;
    }

    public boolean ColorUtils() {
        return this.ColorUtils.get();
    }

    public <ToValue> DataSource<Key, ToValue> ColorUtilsCompanion(Function<List<Value>, List<ToValue>> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return new WrapperDataSource(this, p0);
    }

    public void IsEnabledMessage(InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.add(p0);
    }

    public void IsEnabledMessageCompanion(InvalidatedCallback p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.remove(p0);
    }

    public void IsEnabledMessageCompanion() {
        if (this.ColorUtils.compareAndSet(false, true)) {
            Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                ((InvalidatedCallback) it.next()).IsEnabledMessage();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u000f\u001a\u0004\u0018\u00018\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\r\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0013\u001a\u00020\u00038\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\r\u0010\u0019"}, d2 = {"Landroidx/paging/DataSource$Params;", "", "K", "Landroidx/paging/LoadType;", "p0", "p1", "", "p2", "", "p3", "p4", "<init>", "(Landroidx/paging/LoadType;Ljava/lang/Object;IZI)V", "IsEnabledMessage", "I", "FlutterError", "()I", "ColorUtils", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "IsEnabledMessageCompanion", "Z", "()Z", "Landroidx/paging/LoadType;", "()Landroidx/paging/LoadType;"}, k = 1, mv = {1, 4, 2})
    public static final class Params<K> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final K FlutterError;
        private final LoadType ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtils;
        private final boolean IsEnabledMessageCompanion;

        public Params(LoadType loadType, K k, int i, boolean z, int i2) {
            Intrinsics.checkNotNullParameter(loadType, "");
            this.ColorUtilsCompanion = loadType;
            this.FlutterError = k;
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = z;
            this.IsEnabledMessage = i2;
            if (loadType != LoadType.REFRESH && k == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final LoadType getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final boolean getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final K ColorUtilsCompanion() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 \u0019*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0019B?\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u000f\u0010\u0014R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018"}, d2 = {"Landroidx/paging/DataSource$BaseResult;", "", "Value", "", "p0", "p1", "p2", "", "p3", "p4", "<init>", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "Ljava/util/List;", "IsEnabledMessage", "I", "ColorUtilsCompanion", "()I", "ColorUtils", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "Companion"}, k = 1, mv = {1, 4, 2})
    public static final class BaseResult<Value> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Object IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Object ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public final List<Value> IsEnabledMessageCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public BaseResult(List<? extends Value> list, Object obj, Object obj2, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessageCompanion = list;
            this.ColorUtils = obj;
            this.IsEnabledMessage = obj2;
            this.FlutterError = i;
            this.ColorUtilsCompanion = i2;
            if (i < 0 && i != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Position must be non-negative");
            }
            if (list.isEmpty() && (i > 0 || i2 > 0)) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
            if (i2 < 0 && i2 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
        }

        public final boolean equals(Object p0) {
            if (!(p0 instanceof BaseResult)) {
                return false;
            }
            BaseResult baseResult = (BaseResult) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, baseResult.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, baseResult.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, baseResult.IsEnabledMessage) && this.FlutterError == baseResult.FlutterError && this.ColorUtilsCompanion == baseResult.ColorUtilsCompanion;
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00040\u0006\"\b\b\u0003\u0010\u0004*\u00020\u0001\"\b\b\u0004\u0010\u0005*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\u001e\u0010\n\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\t0\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006\"\b\b\u0003\u0010\r*\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/paging/DataSource$BaseResult$Companion;", "", "<init>", "()V", "ToValue", "Value", "Landroidx/paging/DataSource$BaseResult;", "p0", "Landroidx/arch/core/util/Function;", "", "p1", "FlutterError", "(Landroidx/paging/DataSource$BaseResult;Landroidx/arch/core/util/Function;)Landroidx/paging/DataSource$BaseResult;", "T", "IsEnabledMessage", "()Landroidx/paging/DataSource$BaseResult;"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static <T> BaseResult<T> IsEnabledMessage() {
                return new BaseResult<>(CollectionsKt.emptyList(), null, null, 0, 0);
            }

            public static <ToValue, Value> BaseResult<Value> FlutterError(BaseResult<ToValue> p0, Function<List<ToValue>, List<Value>> p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Companion companion = DataSource.INSTANCE;
                return new BaseResult<>(Companion.ColorUtils(p1, p0.IsEnabledMessageCompanion), p0.getColorUtils(), p0.getIsEnabledMessage(), p0.getFlutterError(), p0.getColorUtilsCompanion());
            }
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Object getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Object getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00030\u0007\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/paging/DataSource$Companion;", "", "<init>", "()V", "A", "B", "Landroidx/arch/core/util/Function;", "", "p0", "p1", "ColorUtils", "(Landroidx/arch/core/util/Function;Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <A, B> List<B> ColorUtils(Function<List<A>, List<B>> p0, List<? extends A> p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            List<B> listFlutterError = p0.FlutterError(p1);
            if (listFlutterError.size() != p1.size()) {
                StringBuilder sb = new StringBuilder("Invalid Function ");
                sb.append(p0);
                sb.append(" changed return size. This is not supported.");
                throw new IllegalStateException(sb.toString());
            }
            Intrinsics.checkNotNullExpressionValue(listFlutterError, "");
            return listFlutterError;
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final KeyType getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }
}
