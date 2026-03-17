package androidx.paging;

import androidx.paging.DataSource;
import androidx.paging.PagingSource;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001c*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001cB#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0010R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\f\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/LegacyPagingSource;", "", "Key", "Value", "Landroidx/paging/PagingSource;", "Lkotlinx/coroutines/CoroutineDispatcher;", "p0", "Landroidx/paging/DataSource;", "p1", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/paging/DataSource;)V", "Landroidx/paging/PagingState;", "IsEnabledMessage", "(Landroidx/paging/PagingState;)Ljava/lang/Object;", "Landroidx/paging/PagingSource$LoadParams;", "Landroidx/paging/PagingSource$LoadResult;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Landroidx/paging/DataSource;", "()Landroidx/paging/DataSource;", "FlutterError", "ColorUtilsCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "", "()Z", "", "I", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 4, 2})
public final class LegacyPagingSource<Key, Value> extends PagingSource<Key, Value> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DataSource<Key, Value> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CoroutineDispatcher ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.paging.LegacyPagingSource$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "ColorUtilsCompanion", "()V"}, k = 3, mv = {1, 4, 2})
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            ColorUtilsCompanion();
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion() {
            ((LegacyPagingSource) this.receiver).FlutterError();
        }

        AnonymousClass1(LegacyPagingSource legacyPagingSource) {
            super(0, legacyPagingSource, LegacyPagingSource.class, "FlutterError", "FlutterError()V", 0);
        }
    }

    public LegacyPagingSource(CoroutineDispatcher coroutineDispatcher, DataSource<Key, Value> dataSource) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        Intrinsics.checkNotNullParameter(dataSource, "");
        this.ColorUtils = coroutineDispatcher;
        this.FlutterError = dataSource;
        this.IsEnabledMessageCompanion = Integer.MIN_VALUE;
        dataSource.IsEnabledMessage((DataSource.InvalidatedCallback) new LegacyPagingSource$sam$androidx_paging_DataSource_InvalidatedCallback$0(new AnonymousClass1(this)));
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.paging.LegacyPagingSource.2

            /* JADX INFO: renamed from: androidx.paging.LegacyPagingSource$2$1, reason: invalid class name */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "FlutterError", "()V"}, k = 3, mv = {1, 4, 2})
            static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    ((LegacyPagingSource) this.receiver).FlutterError();
                }

                AnonymousClass1(LegacyPagingSource legacyPagingSource) {
                    super(0, legacyPagingSource, LegacyPagingSource.class, "FlutterError", "FlutterError()V", 0);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            public final void ColorUtils() {
                LegacyPagingSource.this.IsEnabledMessage().IsEnabledMessageCompanion(new LegacyPagingSource$sam$androidx_paging_DataSource_InvalidatedCallback$0(new AnonymousClass1(LegacyPagingSource.this)));
                LegacyPagingSource.this.IsEnabledMessage().IsEnabledMessageCompanion();
            }

            {
                super(0);
            }
        };
        Intrinsics.checkNotNullParameter(function0, "");
        this.ColorUtilsCompanion.add(function0);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(GlobalScope.INSTANCE, coroutineDispatcher, null, new AnonymousClass3(null), 2, null);
    }

    /* JADX INFO: renamed from: androidx.paging.LegacyPagingSource$3, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LegacyPagingSource.kt", FlutterError = "androidx.paging.LegacyPagingSource$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int IsEnabledMessage;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.IsEnabledMessage != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!LegacyPagingSource.this.IsEnabledMessageCompanion.get() && LegacyPagingSource.this.IsEnabledMessage().ColorUtils()) {
                LegacyPagingSource.this.FlutterError();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return new AnonymousClass3(continuation);
        }

        AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, androidx.paging.DataSource$Params] */
    @Override // androidx.paging.PagingSource
    public final Object IsEnabledMessage(PagingSource.LoadParams<Key> loadParams, Continuation<? super PagingSource.LoadResult<Key, Value>> continuation) {
        LoadType loadType;
        int flutterError;
        boolean z = loadParams instanceof PagingSource.LoadParams.Refresh;
        if (z) {
            loadType = LoadType.REFRESH;
        } else if (loadParams instanceof PagingSource.LoadParams.Append) {
            loadType = LoadType.APPEND;
        } else {
            if (!(loadParams instanceof PagingSource.LoadParams.Prepend)) {
                throw new NoWhenBranchMatchedException();
            }
            loadType = LoadType.PREPEND;
        }
        LoadType loadType2 = loadType;
        if (this.IsEnabledMessageCompanion == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            if (z && loadParams.getFlutterError() % 3 == 0) {
                flutterError = loadParams.getFlutterError() / 3;
            } else {
                flutterError = loadParams.getFlutterError();
            }
            this.IsEnabledMessageCompanion = flutterError;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new DataSource.Params(loadType2, loadParams.IsEnabledMessageCompanion(), loadParams.getFlutterError(), loadParams.getIsEnabledMessage(), this.IsEnabledMessageCompanion);
        return BuildersKt.IsEnabledMessageCompanion(this.ColorUtils, new LegacyPagingSource$load$2(this, objectRef, loadParams, null), continuation);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.paging.PagingSource
    public final Key IsEnabledMessage(PagingState<Key, Value> p0) {
        PagingSource.LoadResult.Page<Key, Value> page;
        Key keyToggleMessageCompanion;
        Value value;
        Intrinsics.checkNotNullParameter(p0, "");
        int i = WhenMappings.$EnumSwitchMapping$0[this.FlutterError.getToggleMessageCompanion().ordinal()];
        int i2 = 0;
        PagingSource.LoadResult.Page<Key, Value> page2 = null;
        if (i == 1) {
            Integer isEnabledMessageCompanion = p0.getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion == null) {
                return null;
            }
            int iIntValue = isEnabledMessageCompanion.intValue();
            int size = iIntValue - ((PagingState) p0).FlutterError;
            for (int i3 = 0; i3 < CollectionsKt.getLastIndex(p0.FlutterError()) && size > CollectionsKt.getLastIndex(p0.FlutterError().get(i3).ColorUtilsCompanion()); i3++) {
                size -= p0.FlutterError().get(i3).ColorUtilsCompanion().size();
            }
            List<PagingSource.LoadResult.Page<Key, Value>> list = p0.IsEnabledMessage;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((PagingSource.LoadResult.Page) it.next()).ColorUtilsCompanion().isEmpty()) {
                        int size2 = iIntValue - ((PagingState) p0).FlutterError;
                        int i4 = 0;
                        while (i4 < CollectionsKt.getLastIndex(p0.FlutterError()) && size2 > CollectionsKt.getLastIndex(p0.FlutterError().get(i4).ColorUtilsCompanion())) {
                            size2 -= p0.FlutterError().get(i4).ColorUtilsCompanion().size();
                            i4++;
                        }
                        if (size2 < 0) {
                            page = (PagingSource.LoadResult.Page) CollectionsKt.first((List) p0.IsEnabledMessage);
                        } else {
                            page = p0.IsEnabledMessage.get(i4);
                        }
                        page2 = page;
                    }
                }
            }
            if (page2 == null || (keyToggleMessageCompanion = page2.ToggleMessageCompanion()) == null) {
                keyToggleMessageCompanion = (Key) 0;
            }
            if (keyToggleMessageCompanion != null) {
                return (Key) Integer.valueOf(keyToggleMessageCompanion.intValue() + size);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        if (i == 2) {
            return null;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Integer isEnabledMessageCompanion2 = p0.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion2 == null) {
            return null;
        }
        int iIntValue2 = isEnabledMessageCompanion2.intValue();
        List<PagingSource.LoadResult.Page<Key, Value>> list2 = p0.IsEnabledMessage;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            value = (Value) null;
        } else {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!((PagingSource.LoadResult.Page) it2.next()).ColorUtilsCompanion().isEmpty()) {
                    int size3 = iIntValue2 - ((PagingState) p0).FlutterError;
                    while (i2 < CollectionsKt.getLastIndex(p0.FlutterError()) && size3 > CollectionsKt.getLastIndex(p0.FlutterError().get(i2).ColorUtilsCompanion())) {
                        size3 -= p0.FlutterError().get(i2).ColorUtilsCompanion().size();
                        i2++;
                    }
                    Iterator<T> it3 = p0.IsEnabledMessage.iterator();
                    while (it3.hasNext()) {
                        PagingSource.LoadResult.Page page3 = (PagingSource.LoadResult.Page) it3.next();
                        if (!page3.ColorUtilsCompanion().isEmpty()) {
                            List<PagingSource.LoadResult.Page<Key, Value>> list3 = p0.IsEnabledMessage;
                            ListIterator<PagingSource.LoadResult.Page<Key, Value>> listIterator = list3.listIterator(list3.size());
                            while (listIterator.hasPrevious()) {
                                PagingSource.LoadResult.Page<Key, Value> pagePrevious = listIterator.previous();
                                if (!pagePrevious.ColorUtilsCompanion().isEmpty()) {
                                    if (size3 < 0) {
                                        value = (Value) CollectionsKt.first((List) page3.ColorUtilsCompanion());
                                    } else if (i2 == CollectionsKt.getLastIndex(p0.IsEnabledMessage) && size3 > CollectionsKt.getLastIndex(((PagingSource.LoadResult.Page) CollectionsKt.last((List) p0.IsEnabledMessage)).ColorUtilsCompanion())) {
                                        value = (Value) CollectionsKt.last((List) pagePrevious.ColorUtilsCompanion());
                                    } else {
                                        value = p0.IsEnabledMessage.get(i2).ColorUtilsCompanion().get(size3);
                                    }
                                }
                            }
                            throw new NoSuchElementException("List contains no element matching the predicate.");
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
            value = (Value) null;
        }
        if (value != null) {
            return (Key) this.FlutterError.IsEnabledMessage(value);
        }
        return null;
    }

    @Override // androidx.paging.PagingSource
    public final boolean ColorUtilsCompanion() {
        return this.FlutterError.getToggleMessageCompanion() == DataSource.KeyType.POSITIONAL;
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataSource.KeyType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[DataSource.KeyType.POSITIONAL.ordinal()] = 1;
            iArr[DataSource.KeyType.PAGE_KEYED.ordinal()] = 2;
            iArr[DataSource.KeyType.ITEM_KEYED.ordinal()] = 3;
        }
    }

    public final DataSource<Key, Value> IsEnabledMessage() {
        return this.FlutterError;
    }
}
