package androidx.paging;

import com.google.common.net.HttpHeaders;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\b\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H&¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u0005J-\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\fH¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00160\u00158\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PagingSource;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/PagingState;", "p0", "IsEnabledMessage", "(Landroidx/paging/PagingState;)Ljava/lang/Object;", "", "FlutterError", "Landroidx/paging/PagingSource$LoadParams;", "Landroidx/paging/PagingSource$LoadResult;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessageCompanion", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "ColorUtilsCompanion", "()Z", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function0;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "LoadParams", "LoadResult"}, k = 1, mv = {1, 4, 2})
public abstract class PagingSource<Key, Value> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final CopyOnWriteArrayList<Function0<Unit>> ColorUtilsCompanion = new CopyOnWriteArrayList<>();
    final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean(false);

    public boolean ColorUtilsCompanion() {
        return false;
    }

    public abstract Object IsEnabledMessage(LoadParams<Key> loadParams, Continuation<? super LoadResult<Key, Value>> continuation);

    public abstract Key IsEnabledMessage(PagingState<Key, Value> p0);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u0012*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u0013\u0012\u0014\u0015B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00018\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011\u0082\u0001\u0003\u0016\u0017\u0018"}, d2 = {"Landroidx/paging/PagingSource$LoadParams;", "", "Key", "", "p0", "", "p1", "<init>", "(IZ)V", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "IsEnabledMessage", "I", "ColorUtils", "()I", "FlutterError", "Z", "()Z", "Companion", "Append", "Prepend", HttpHeaders.REFRESH, "Landroidx/paging/PagingSource$LoadParams$Refresh;", "Landroidx/paging/PagingSource$LoadParams$Append;", "Landroidx/paging/PagingSource$LoadParams$Prepend;"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadParams<Key> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        public abstract Key IsEnabledMessageCompanion();

        private LoadParams(int i, boolean z) {
            this.FlutterError = i;
            this.IsEnabledMessage = z;
        }

        public /* synthetic */ LoadParams(int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, z);
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00018\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r"}, d2 = {"Landroidx/paging/PagingSource$LoadParams$Refresh;", "", "Key", "Landroidx/paging/PagingSource$LoadParams;", "p0", "", "p1", "", "p2", "<init>", "(Ljava/lang/Object;IZ)V", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
        public static final class Refresh<Key> extends LoadParams<Key> {

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final Key IsEnabledMessage;

            public Refresh(Key key, int i, boolean z) {
                super(i, z, null);
                this.IsEnabledMessage = key;
            }

            @Override // androidx.paging.PagingSource.LoadParams
            public final Key IsEnabledMessageCompanion() {
                return this.IsEnabledMessage;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00028\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/PagingSource$LoadParams$Append;", "", "Key", "Landroidx/paging/PagingSource$LoadParams;", "p0", "", "p1", "", "p2", "<init>", "(Ljava/lang/Object;IZ)V", "FlutterError", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
        public static final class Append<Key> extends LoadParams<Key> {

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final Key IsEnabledMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Append(Key key, int i, boolean z) {
                super(i, z, null);
                Intrinsics.checkNotNullParameter(key, "");
                this.IsEnabledMessage = key;
            }

            @Override // androidx.paging.PagingSource.LoadParams
            public final Key IsEnabledMessageCompanion() {
                return this.IsEnabledMessage;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00028\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/PagingSource$LoadParams$Prepend;", "", "Key", "Landroidx/paging/PagingSource$LoadParams;", "p0", "", "p1", "", "p2", "<init>", "(Ljava/lang/Object;IZ)V", "FlutterError", "Ljava/lang/Object;", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {1, 4, 2})
        public static final class Prepend<Key> extends LoadParams<Key> {

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final Key ColorUtils;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Prepend(Key key, int i, boolean z) {
                super(i, z, null);
                Intrinsics.checkNotNullParameter(key, "");
                this.ColorUtils = key;
            }

            @Override // androidx.paging.PagingSource.LoadParams
            public final Key IsEnabledMessageCompanion() {
                return this.ColorUtils;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00030\f\"\b\b\u0003\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/PagingSource$LoadParams$Companion;", "", "<init>", "()V", "Key", "Landroidx/paging/LoadType;", "p0", "p1", "", "p2", "", "p3", "Landroidx/paging/PagingSource$LoadParams;", "IsEnabledMessage", "(Landroidx/paging/LoadType;Ljava/lang/Object;IZ)Landroidx/paging/PagingSource$LoadParams;"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static <Key> LoadParams<Key> IsEnabledMessage(LoadType p0, Key p1, int p2, boolean p3) {
                Intrinsics.checkNotNullParameter(p0, "");
                int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
                if (i == 1) {
                    return new Refresh(p1, p2, p3);
                }
                if (i == 2) {
                    if (p1 != null) {
                        return new Prepend(p1, p2, p3);
                    }
                    throw new IllegalArgumentException("key cannot be null for prepend".toString());
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (p1 != null) {
                    return new Append(p1, p2, p3);
                }
                throw new IllegalArgumentException("key cannot be null for append".toString());
            }

            @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LoadType.values().length];
                    $EnumSwitchMapping$0 = iArr;
                    iArr[LoadType.REFRESH.ordinal()] = 1;
                    iArr[LoadType.PREPEND.ordinal()] = 2;
                    iArr[LoadType.APPEND.ordinal()] = 3;
                }
            }
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t"}, d2 = {"Landroidx/paging/PagingSource$LoadResult;", "", "Key", "Value", "<init>", "()V", "Error", "Page", "Landroidx/paging/PagingSource$LoadResult$Error;", "Landroidx/paging/PagingSource$LoadResult$Page;"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadResult<Key, Value> {
        private LoadResult() {
        }

        public /* synthetic */ LoadResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u0000 \"*\b\b\u0004\u0010\u0002*\u00020\u0001*\b\b\u0005\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0004:\u0001\"B=\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00050\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00050\u00058\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001d\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u001a\u001a\u0004\u0018\u00018\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u001c\u0010\u0016\u001a\u0004\u0018\u00018\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001f"}, d2 = {"Landroidx/paging/PagingSource$LoadResult$Page;", "", "Key", "Value", "Landroidx/paging/PagingSource$LoadResult;", "", "p0", "p1", "p2", "", "p3", "p4", "<init>", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "()Ljava/util/List;", "ColorUtils", "I", "IsEnabledMessage", "FlutterError", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ToggleMessage", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {1, 4, 2})
        public static final /* data */ class Page<Key, Value> extends LoadResult<Key, Value> {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private static final Page IsEnabledMessage = new Page(CollectionsKt.emptyList(), null, null, 0, 0);

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final int FlutterError;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final Key ColorUtils;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final List<Value> ColorUtilsCompanion;

            /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
            private final Key IsEnabledMessageCompanion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Page(List<? extends Value> list, Key key, Key key2, int i, int i2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "");
                this.ColorUtilsCompanion = list;
                this.IsEnabledMessageCompanion = key;
                this.ColorUtils = key2;
                this.FlutterError = i;
                this.IsEnabledMessage = i2;
                if (i != Integer.MIN_VALUE && i < 0) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative".toString());
                }
                if (i2 != Integer.MIN_VALUE && i2 < 0) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative".toString());
                }
            }

            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/paging/PagingSource$LoadResult$Page$Companion;", "", "<init>", "()V", "Landroidx/paging/PagingSource$LoadResult$Page;", "", "IsEnabledMessage", "Landroidx/paging/PagingSource$LoadResult$Page;", "FlutterError", "()Landroidx/paging/PagingSource$LoadResult$Page;"}, k = 1, mv = {1, 4, 2})
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public static Page FlutterError() {
                    return Page.IsEnabledMessage;
                }
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Page(ColorUtilsCompanion=");
                sb.append(this.ColorUtilsCompanion);
                sb.append(", IsEnabledMessageCompanion=");
                sb.append(this.IsEnabledMessageCompanion);
                sb.append(", ColorUtils=");
                sb.append(this.ColorUtils);
                sb.append(", FlutterError=");
                sb.append(this.FlutterError);
                sb.append(", IsEnabledMessage=");
                sb.append(this.IsEnabledMessage);
                sb.append(")");
                return sb.toString();
            }

            public final int hashCode() {
                List<Value> list = this.ColorUtilsCompanion;
                int iHashCode = list != null ? list.hashCode() : 0;
                Key key = this.IsEnabledMessageCompanion;
                int iHashCode2 = key != null ? key.hashCode() : 0;
                Key key2 = this.ColorUtils;
                return (((((((iHashCode * 31) + iHashCode2) * 31) + (key2 != null ? key2.hashCode() : 0)) * 31) + this.FlutterError) * 31) + this.IsEnabledMessage;
            }

            public final Key ToggleMessageCompanion() {
                return this.IsEnabledMessageCompanion;
            }

            public final Key IsEnabledMessage() {
                return this.ColorUtils;
            }

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
            public final int getFlutterError() {
                return this.FlutterError;
            }

            /* JADX INFO: renamed from: ColorUtils, reason: from getter */
            public final int getIsEnabledMessage() {
                return this.IsEnabledMessage;
            }

            public final List<Value> ColorUtilsCompanion() {
                return this.ColorUtilsCompanion;
            }

            public final boolean equals(Object p0) {
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Page)) {
                    return false;
                }
                Page page = (Page) p0;
                return Intrinsics.areEqual(this.ColorUtilsCompanion, page.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, page.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, page.ColorUtils) && this.FlutterError == page.FlutterError && this.IsEnabledMessage == page.IsEnabledMessage;
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\b\u0018\u0000*\b\b\u0004\u0010\u0002*\u00020\u0001*\b\b\u0005\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0004J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Landroidx/paging/PagingSource$LoadResult$Error;", "", "Key", "Value", "Landroidx/paging/PagingSource$LoadResult;", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;"}, k = 1, mv = {1, 4, 2})
        public static final /* data */ class Error<Key, Value> extends LoadResult<Key, Value> {
            private final Throwable IsEnabledMessageCompanion;

            public final String toString() {
                StringBuilder sb = new StringBuilder("Error(IsEnabledMessageCompanion=");
                sb.append(this.IsEnabledMessageCompanion);
                sb.append(")");
                return sb.toString();
            }

            public final int hashCode() {
                Throwable th = this.IsEnabledMessageCompanion;
                if (th != null) {
                    return th.hashCode();
                }
                return 0;
            }

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
            public final Throwable getIsEnabledMessageCompanion() {
                return this.IsEnabledMessageCompanion;
            }

            public final boolean equals(Object p0) {
                if (this != p0) {
                    return (p0 instanceof Error) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Error) p0).IsEnabledMessageCompanion);
                }
                return true;
            }
        }
    }

    public final void FlutterError() {
        if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
            Iterator<T> it = this.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
        }
    }
}
