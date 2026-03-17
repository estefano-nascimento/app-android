package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.TransformablePage;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0003\u000f\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJM\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u000b*\u00020\u00012(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\nJG\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u000b*\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\n\u0082\u0001\u0003\u0012\u0013\u0014\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PageEvent;", "", "T", "<init>", "()V", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "p0", "ColorUtils", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "FlutterError", "ColorUtilsCompanion", "Drop", "Insert", "LoadStateUpdate", "Landroidx/paging/PageEvent$Insert;", "Landroidx/paging/PageEvent$Drop;", "Landroidx/paging/PageEvent$LoadStateUpdate;"}, k = 1, mv = {1, 4, 2})
public abstract class PageEvent<T> {
    public Object ColorUtils(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super PageEvent<T>> continuation) {
        return this;
    }

    public <R> Object ColorUtilsCompanion(Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super PageEvent<R>> continuation) {
        return this;
    }

    public <R> Object FlutterError(Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, Continuation<? super PageEvent<R>> continuation) {
        return this;
    }

    private PageEvent() {
    }

    public /* synthetic */ PageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u0000 +*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001+B=\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u0017*\u00020\u00012(\u0010\u0005\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00180\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u0017*\u00020\u00012\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u001c\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0019\u0010%R&\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b#\u0010'R\u001a\u0010!\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b\u0015\u0010\u001bR\u001a\u0010#\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b*\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PageEvent$Insert;", "", "T", "Landroidx/paging/PageEvent;", "Landroidx/paging/LoadType;", "p0", "", "Landroidx/paging/TransformablePage;", "p1", "", "p2", "p3", "Landroidx/paging/CombinedLoadStates;", "p4", "<init>", "(Landroidx/paging/LoadType;Ljava/util/List;IILandroidx/paging/CombinedLoadStates;)V", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "ColorUtils", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "FlutterError", "hashCode", "()I", "ColorUtilsCompanion", "", "toString", "()Ljava/lang/String;", "Landroidx/paging/CombinedLoadStates;", "IsEnabledMessage", "()Landroidx/paging/CombinedLoadStates;", "IsEnabledMessageCompanion", "Landroidx/paging/LoadType;", "()Landroidx/paging/LoadType;", "Ljava/util/List;", "()Ljava/util/List;", "I", "ToggleMessageCompanion", "WakelockPlusApi", "Companion"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class Insert<T> extends PageEvent<T> {
        private static final Insert<Object> ColorUtils;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CombinedLoadStates ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final List<TransformablePage<T>> ColorUtils;
        private final int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final LoadType FlutterError;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, CombinedLoadStates combinedLoadStates, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadType, list, i, i2, combinedLoadStates);
        }

        private Insert(LoadType loadType, List<TransformablePage<T>> list, int i, int i2, CombinedLoadStates combinedLoadStates) {
            super(null);
            this.FlutterError = loadType;
            this.ColorUtils = list;
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i2;
            this.ColorUtilsCompanion = combinedLoadStates;
            if (loadType != LoadType.APPEND && i < 0) {
                StringBuilder sb = new StringBuilder("Prepend insert defining placeholdersBefore must be > 0, but was ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (loadType != LoadType.PREPEND && i2 < 0) {
                StringBuilder sb2 = new StringBuilder("Append insert defining placeholdersAfter must be > 0, but was ");
                sb2.append(i2);
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            if (loadType == LoadType.REFRESH && !(!list.isEmpty())) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.".toString());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0102  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0097 -> B:18:0x00bc). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00f0 -> B:24:0x00f8). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <R> java.lang.Object ColorUtilsCompanion(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r19, kotlin.coroutines.Continuation<? super androidx.paging.PageEvent<R>> r20) {
            /*
                Method dump skipped, instruction units count: 306
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.ColorUtilsCompanion(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0142 A[LOOP:0: B:32:0x0138->B:34:0x0142, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009f -> B:18:0x00c7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0115 -> B:27:0x0121). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <R> java.lang.Object FlutterError(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Iterable<? extends R>>, ? extends java.lang.Object> r19, kotlin.coroutines.Continuation<? super androidx.paging.PageEvent<R>> r20) {
            /*
                Method dump skipped, instruction units count: 389
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.FlutterError(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009a -> B:18:0x00c2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x010b -> B:27:0x0119). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object ColorUtils(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r19, kotlin.coroutines.Continuation<? super androidx.paging.PageEvent<T>> r20) {
            /*
                Method dump skipped, instruction units count: 369
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageEvent.Insert.ColorUtils(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\f\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\f\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\f\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\f8\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/paging/PageEvent$Insert$Companion;", "", "<init>", "()V", "T", "", "Landroidx/paging/TransformablePage;", "p0", "", "p1", "Landroidx/paging/CombinedLoadStates;", "p2", "Landroidx/paging/PageEvent$Insert;", "IsEnabledMessageCompanion", "(Ljava/util/List;ILandroidx/paging/CombinedLoadStates;)Landroidx/paging/PageEvent$Insert;", "ColorUtilsCompanion", "p3", "IsEnabledMessage", "(Ljava/util/List;IILandroidx/paging/CombinedLoadStates;)Landroidx/paging/PageEvent$Insert;", "ColorUtils", "Landroidx/paging/PageEvent$Insert;", "FlutterError", "()Landroidx/paging/PageEvent$Insert;"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static <T> Insert<T> IsEnabledMessage(List<TransformablePage<T>> p0, int p1, int p2, CombinedLoadStates p3) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p3, "");
                return new Insert<>(LoadType.REFRESH, p0, p1, p2, p3, null);
            }

            public static <T> Insert<T> ColorUtilsCompanion(List<TransformablePage<T>> p0, int p1, CombinedLoadStates p2) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p2, "");
                return new Insert<>(LoadType.PREPEND, p0, p1, -1, p2, null);
            }

            public static <T> Insert<T> IsEnabledMessageCompanion(List<TransformablePage<T>> p0, int p1, CombinedLoadStates p2) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p2, "");
                return new Insert<>(LoadType.APPEND, p0, -1, p1, p2, null);
            }

            public static Insert<Object> FlutterError() {
                return Insert.ColorUtils;
            }
        }

        static {
            TransformablePage.Companion companion = TransformablePage.INSTANCE;
            List listListOf = CollectionsKt.listOf(TransformablePage.Companion.ColorUtilsCompanion());
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
            LoadState.NotLoading notLoadingIsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessage();
            LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
            LoadState.NotLoading notLoadingIsEnabledMessageCompanion = LoadState.NotLoading.Companion.IsEnabledMessageCompanion();
            LoadState.NotLoading.Companion companion4 = LoadState.NotLoading.INSTANCE;
            LoadState.NotLoading notLoadingIsEnabledMessageCompanion2 = LoadState.NotLoading.Companion.IsEnabledMessageCompanion();
            LoadState.NotLoading.Companion companion5 = LoadState.NotLoading.INSTANCE;
            LoadState.NotLoading notLoadingIsEnabledMessage2 = LoadState.NotLoading.Companion.IsEnabledMessage();
            LoadState.NotLoading.Companion companion6 = LoadState.NotLoading.INSTANCE;
            LoadState.NotLoading notLoadingIsEnabledMessageCompanion3 = LoadState.NotLoading.Companion.IsEnabledMessageCompanion();
            LoadState.NotLoading.Companion companion7 = LoadState.NotLoading.INSTANCE;
            ColorUtils = Companion.IsEnabledMessage(listListOf, 0, 0, new CombinedLoadStates(notLoadingIsEnabledMessage, notLoadingIsEnabledMessageCompanion, notLoadingIsEnabledMessageCompanion2, new LoadStates(notLoadingIsEnabledMessage2, notLoadingIsEnabledMessageCompanion3, LoadState.NotLoading.Companion.IsEnabledMessageCompanion()), null, 16, null));
        }

        public static /* synthetic */ Insert IsEnabledMessage(Insert insert, CombinedLoadStates combinedLoadStates) {
            LoadType loadType = insert.FlutterError;
            List<TransformablePage<T>> list = insert.ColorUtils;
            int i = insert.IsEnabledMessageCompanion;
            int i2 = insert.IsEnabledMessage;
            Intrinsics.checkNotNullParameter(loadType, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(combinedLoadStates, "");
            return new Insert(loadType, list, i, i2, combinedLoadStates);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Insert(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            LoadType loadType = this.FlutterError;
            int iHashCode = loadType != null ? loadType.hashCode() : 0;
            List<TransformablePage<T>> list = this.ColorUtils;
            int iHashCode2 = list != null ? list.hashCode() : 0;
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            CombinedLoadStates combinedLoadStates = this.ColorUtilsCompanion;
            return (((((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + i2) * 31) + (combinedLoadStates != null ? combinedLoadStates.hashCode() : 0);
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final List<TransformablePage<T>> IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final LoadType getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final CombinedLoadStates getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Insert)) {
                return false;
            }
            Insert insert = (Insert) p0;
            return Intrinsics.areEqual(this.FlutterError, insert.FlutterError) && Intrinsics.areEqual(this.ColorUtils, insert.ColorUtils) && this.IsEnabledMessageCompanion == insert.IsEnabledMessageCompanion && this.IsEnabledMessage == insert.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtilsCompanion, insert.ColorUtilsCompanion);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0018\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u001b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001b\u0010\u0010"}, d2 = {"Landroidx/paging/PageEvent$Drop;", "", "T", "Landroidx/paging/PageEvent;", "Landroidx/paging/LoadType;", "p0", "", "p1", "p2", "p3", "<init>", "(Landroidx/paging/LoadType;III)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/paging/LoadType;", "ColorUtils", "()Landroidx/paging/LoadType;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class Drop<T> extends PageEvent<T> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final LoadType ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Drop(LoadType loadType, int i, int i2, int i3) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "");
            this.ColorUtils = loadType;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = i2;
            this.FlutterError = i3;
            if (loadType == LoadType.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND".toString());
            }
            if ((i2 - i) + 1 <= 0) {
                StringBuilder sb = new StringBuilder("Drop count must be > 0, but was ");
                sb.append((i2 - i) + 1);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (i3 >= 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder("Invalid placeholdersRemaining ");
            sb2.append(i3);
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Drop(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            LoadType loadType = this.ColorUtils;
            return ((((((loadType != null ? loadType.hashCode() : 0) * 31) + this.ColorUtilsCompanion) * 31) + this.IsEnabledMessageCompanion) * 31) + this.FlutterError;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final LoadType getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Drop)) {
                return false;
            }
            Drop drop = (Drop) p0;
            return Intrinsics.areEqual(this.ColorUtils, drop.ColorUtils) && this.ColorUtilsCompanion == drop.ColorUtilsCompanion && this.IsEnabledMessageCompanion == drop.IsEnabledMessageCompanion && this.FlutterError == drop.FlutterError;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001f*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u001fB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Landroidx/paging/PageEvent$LoadStateUpdate;", "", "T", "Landroidx/paging/PageEvent;", "Landroidx/paging/LoadType;", "p0", "", "p1", "Landroidx/paging/LoadState;", "p2", "<init>", "(Landroidx/paging/LoadType;ZLandroidx/paging/LoadState;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "()Z", "ColorUtils", "ColorUtilsCompanion", "Landroidx/paging/LoadState;", "FlutterError", "()Landroidx/paging/LoadState;", "Landroidx/paging/LoadType;", "IsEnabledMessageCompanion", "()Landroidx/paging/LoadType;", "Companion"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class LoadStateUpdate<T> extends PageEvent<T> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final LoadType IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final LoadState FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadStateUpdate(LoadType loadType, boolean z, LoadState loadState) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "");
            Intrinsics.checkNotNullParameter(loadState, "");
            this.IsEnabledMessageCompanion = loadType;
            this.ColorUtils = z;
            this.FlutterError = loadState;
            if (loadType == LoadType.REFRESH && !z && (loadState instanceof LoadState.NotLoading) && loadState.getColorUtilsCompanion()) {
                throw new IllegalArgumentException("LoadStateUpdate for local REFRESH may not set endOfPaginationReached = true".toString());
            }
            if (!Companion.IsEnabledMessageCompanion(loadState, z)) {
                throw new IllegalArgumentException("LoadStateUpdates cannot be used to dispatch NotLoading unless it is from remote mediator and remote mediator reached end of pagination.".toString());
            }
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/paging/PageEvent$LoadStateUpdate$Companion;", "", "<init>", "()V", "Landroidx/paging/LoadState;", "p0", "", "p1", "IsEnabledMessageCompanion", "(Landroidx/paging/LoadState;Z)Z"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static boolean IsEnabledMessageCompanion(LoadState p0, boolean p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                return (p0 instanceof LoadState.Loading) || (p0 instanceof LoadState.Error) || p1;
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LoadStateUpdate(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(")");
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3 */
        public final int hashCode() {
            LoadType loadType = this.IsEnabledMessageCompanion;
            int iHashCode = loadType != null ? loadType.hashCode() : 0;
            boolean z = this.ColorUtils;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            LoadState loadState = this.FlutterError;
            return (((iHashCode * 31) + r2) * 31) + (loadState != null ? loadState.hashCode() : 0);
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final LoadType getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final LoadState getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final boolean getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof LoadStateUpdate)) {
                return false;
            }
            LoadStateUpdate loadStateUpdate = (LoadStateUpdate) p0;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, loadStateUpdate.IsEnabledMessageCompanion) && this.ColorUtils == loadStateUpdate.ColorUtils && Intrinsics.areEqual(this.FlutterError, loadStateUpdate.FlutterError);
        }
    }
}
