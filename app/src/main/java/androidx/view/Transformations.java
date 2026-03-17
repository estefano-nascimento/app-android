package androidx.view;

import androidx.arch.core.util.Function;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001aG\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001c\u0010\u0007\u001a\u0018\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0006\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u00060\u0005¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0007¢\u0006\u0004\b\b\u0010\f\u001aO\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012$\u0010\u0007\u001a \u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0006\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0001¢\u0006\u0002\b\u00060\u0005¢\u0006\u0004\b\r\u0010\t\u001aE\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\f"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Landroidx/lifecycle/LiveData;", "distinctUntilChanged", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "Y", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "transform", "map", "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", "Landroidx/arch/core/util/Function;", "mapFunction", "(Landroidx/lifecycle/LiveData;Landroidx/arch/core/util/Function;)Landroidx/lifecycle/LiveData;", "switchMap", "switchMapFunction"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Transformations {
    public static final <X, Y> LiveData<Y> map(LiveData<X> liveData, Function1<X, Y> function1) {
        Intrinsics.checkNotNullParameter(liveData, "");
        Intrinsics.checkNotNullParameter(function1, "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (liveData.isInitialized()) {
            mediatorLiveData.setValue(function1.invoke(liveData.getValue()));
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>() { // from class: androidx.lifecycle.Transformations.map.1
            final /* synthetic */ MediatorLiveData<Y> $result;
            final /* synthetic */ Function1<X, Y> $transform;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke */
            public final void invoke2(X x2) {
                mediatorLiveData.setValue((Y) function1.invoke(x2));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03071(MediatorLiveData<Y> mediatorLiveData2, Function1<X, Y> function12) {
                super(1);
                mediatorLiveData = mediatorLiveData2;
                function1 = function12;
            }
        }));
        return mediatorLiveData2;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Transformations$map$1 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\n\u0010\u0002\u001a\u0006*\u00028\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Y", "x", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class C03071<X> extends Lambda implements Function1<X, Unit> {
        final /* synthetic */ MediatorLiveData<Y> $result;
        final /* synthetic */ Function1<X, Y> $transform;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke */
        public final void invoke2(X x2) {
            mediatorLiveData.setValue((Y) function1.invoke(x2));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03071(MediatorLiveData<Y> mediatorLiveData2, Function1<X, Y> function12) {
            super(1);
            mediatorLiveData = mediatorLiveData2;
            function1 = function12;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Transformations$map$2 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\n\u0010\u0002\u001a\u0006*\u00028\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Y", "x", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass2<X> extends Lambda implements Function1<X, Unit> {
        final /* synthetic */ Function<X, Y> $mapFunction;
        final /* synthetic */ MediatorLiveData<Y> $result;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke */
        public final void invoke2(X x2) {
            mediatorLiveData.setValue((Y) function.FlutterError(x2));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MediatorLiveData<Y> mediatorLiveData, Function<X, Y> function) {
            super(1);
            mediatorLiveData = mediatorLiveData;
            function = function;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ LiveData map(LiveData liveData, Function function) {
        Intrinsics.checkNotNullParameter(liveData, "");
        Intrinsics.checkNotNullParameter(function, "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>() { // from class: androidx.lifecycle.Transformations.map.2
            final /* synthetic */ Function<X, Y> $mapFunction;
            final /* synthetic */ MediatorLiveData<Y> $result;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke */
            public final void invoke2(X x2) {
                mediatorLiveData.setValue((Y) function.FlutterError(x2));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MediatorLiveData<Y> mediatorLiveData2, Function<X, Y> function2) {
                super(1);
                mediatorLiveData = mediatorLiveData2;
                function = function2;
            }
        }));
        return mediatorLiveData2;
    }

    public static final <X, Y> LiveData<Y> switchMap(LiveData<X> liveData, Function1<X, LiveData<Y>> function1) {
        LiveData<Y> liveDataInvoke;
        Intrinsics.checkNotNullParameter(liveData, "");
        Intrinsics.checkNotNullParameter(function1, "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (liveData.isInitialized() && (liveDataInvoke = function1.invoke(liveData.getValue())) != null && liveDataInvoke.isInitialized()) {
            mediatorLiveData.setValue(liveDataInvoke.getValue());
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>() { // from class: androidx.lifecycle.Transformations.switchMap.1
            final /* synthetic */ Ref.ObjectRef<LiveData<Y>> $liveData;
            final /* synthetic */ MediatorLiveData<Y> $result;
            final /* synthetic */ Function1<X, LiveData<Y>> $transform;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r5v2, types: [T, androidx.lifecycle.LiveData] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX INFO: renamed from: invoke */
            public final void invoke2(X x2) {
                ?? r5 = (LiveData) function1.invoke(x2);
                if (objectRef.element != r5) {
                    if (objectRef.element != 0) {
                        MediatorLiveData<Y> mediatorLiveData2 = mediatorLiveData;
                        T t = objectRef.element;
                        Intrinsics.checkNotNull(t);
                        mediatorLiveData2.removeSource((LiveData<S>) ((LiveData) t));
                    }
                    objectRef.element = r5;
                    if (objectRef.element != 0) {
                        MediatorLiveData<Y> mediatorLiveData3 = mediatorLiveData;
                        T t2 = objectRef.element;
                        Intrinsics.checkNotNull(t2);
                        mediatorLiveData3.addSource((LiveData<S>) ((LiveData) t2), new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Y, Unit>() { // from class: androidx.lifecycle.Transformations.switchMap.1.1
                            final /* synthetic */ MediatorLiveData<Y> $result;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                                invoke2(obj);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke */
                            public final void invoke2(Y y) {
                                mediatorLiveData.setValue(y);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            C00831(MediatorLiveData<Y> mediatorLiveData4) {
                                super(1);
                                mediatorLiveData = mediatorLiveData4;
                            }
                        }));
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.lifecycle.Transformations$switchMap$1$1 */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\n\u0010\u0002\u001a\u0006*\u00028\u00018\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Y", "y", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
            static final class C00831<Y> extends Lambda implements Function1<Y, Unit> {
                final /* synthetic */ MediatorLiveData<Y> $result;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                    invoke2(obj);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke */
                public final void invoke2(Y y) {
                    mediatorLiveData.setValue(y);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00831(MediatorLiveData<Y> mediatorLiveData4) {
                    super(1);
                    mediatorLiveData = mediatorLiveData4;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03081(Function1<X, LiveData<Y>> function12, Ref.ObjectRef<LiveData<Y>> objectRef2, MediatorLiveData<Y> mediatorLiveData2) {
                super(1);
                function1 = function12;
                objectRef = objectRef2;
                mediatorLiveData = mediatorLiveData2;
            }
        }));
        return mediatorLiveData2;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Transformations$switchMap$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Y", "value", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class C03081<X> extends Lambda implements Function1<X, Unit> {
        final /* synthetic */ Ref.ObjectRef<LiveData<Y>> $liveData;
        final /* synthetic */ MediatorLiveData<Y> $result;
        final /* synthetic */ Function1<X, LiveData<Y>> $transform;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [T, androidx.lifecycle.LiveData] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke */
        public final void invoke2(X x2) {
            ?? r5 = (LiveData) function1.invoke(x2);
            if (objectRef.element != r5) {
                if (objectRef.element != 0) {
                    MediatorLiveData<Y> mediatorLiveData2 = mediatorLiveData;
                    T t = objectRef.element;
                    Intrinsics.checkNotNull(t);
                    mediatorLiveData2.removeSource((LiveData<S>) ((LiveData) t));
                }
                objectRef.element = r5;
                if (objectRef.element != 0) {
                    MediatorLiveData<Y> mediatorLiveData3 = mediatorLiveData;
                    T t2 = objectRef.element;
                    Intrinsics.checkNotNull(t2);
                    mediatorLiveData3.addSource((LiveData<S>) ((LiveData) t2), new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Y, Unit>() { // from class: androidx.lifecycle.Transformations.switchMap.1.1
                        final /* synthetic */ MediatorLiveData<Y> $result;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                            invoke2(obj);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke */
                        public final void invoke2(Y y) {
                            mediatorLiveData.setValue(y);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00831(MediatorLiveData<Y> mediatorLiveData4) {
                            super(1);
                            mediatorLiveData = mediatorLiveData4;
                        }
                    }));
                }
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.Transformations$switchMap$1$1 */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\n\u0010\u0002\u001a\u0006*\u00028\u00018\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "Y", "y", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C00831<Y> extends Lambda implements Function1<Y, Unit> {
            final /* synthetic */ MediatorLiveData<Y> $result;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke */
            public final void invoke2(Y y) {
                mediatorLiveData.setValue(y);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00831(MediatorLiveData<Y> mediatorLiveData4) {
                super(1);
                mediatorLiveData = mediatorLiveData4;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03081(Function1<X, LiveData<Y>> function12, Ref.ObjectRef<LiveData<Y>> objectRef2, MediatorLiveData<Y> mediatorLiveData2) {
            super(1);
            function1 = function12;
            objectRef = objectRef2;
            mediatorLiveData = mediatorLiveData2;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Transformations$switchMap$2 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/lifecycle/Transformations$switchMap$2;", "Landroidx/lifecycle/Observer;", "value", "", "onChanged", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/LiveData;", "liveData", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "setLiveData", "(Landroidx/lifecycle/LiveData;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C03092<X> implements Observer<X> {
        final /* synthetic */ MediatorLiveData<Y> $result;
        final /* synthetic */ Function<X, LiveData<Y>> $switchMapFunction;
        private LiveData<Y> liveData;

        C03092(Function<X, LiveData<Y>> function, MediatorLiveData<Y> mediatorLiveData) {
            function = function;
            mediatorLiveData = mediatorLiveData;
        }

        /* JADX WARN: Multi-variable type inference failed */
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
        @Override // androidx.view.Observer
        public final void onChanged(X value) {
            LiveData<Y> liveData = (LiveData) function.FlutterError(value);
            Object obj = this.liveData;
            if (obj == liveData) {
                return;
            }
            if (obj != null) {
                MediatorLiveData<Y> mediatorLiveData = mediatorLiveData;
                Intrinsics.checkNotNull(obj);
                mediatorLiveData.removeSource(obj);
            }
            this.liveData = liveData;
            if (liveData != 0) {
                MediatorLiveData<Y> mediatorLiveData2 = mediatorLiveData;
                Intrinsics.checkNotNull(liveData);
                final MediatorLiveData<Y> mediatorLiveData3 = mediatorLiveData;
                mediatorLiveData2.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Y, Unit>() { // from class: androidx.lifecycle.Transformations$switchMap$2$onChanged$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public final /* bridge */ /* synthetic */ Unit invoke(Object obj2) {
                        invoke2(obj2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Y y) {
                        mediatorLiveData3.setValue(y);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }));
            }
        }

        public final void setLiveData(LiveData<Y> liveData) {
            this.liveData = liveData;
        }

        public final LiveData<Y> getLiveData() {
            return this.liveData;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use kotlin functions, instead of outdated arch core Functions")
    public static final /* synthetic */ LiveData switchMap(LiveData liveData, Function function) {
        Intrinsics.checkNotNullParameter(liveData, "");
        Intrinsics.checkNotNullParameter(function, "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Observer<X>() { // from class: androidx.lifecycle.Transformations.switchMap.2
            final /* synthetic */ MediatorLiveData<Y> $result;
            final /* synthetic */ Function<X, LiveData<Y>> $switchMapFunction;
            private LiveData<Y> liveData;

            C03092(Function<X, LiveData<Y>> function2, MediatorLiveData<Y> mediatorLiveData2) {
                function = function2;
                mediatorLiveData = mediatorLiveData2;
            }

            /* JADX WARN: Multi-variable type inference failed */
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
            @Override // androidx.view.Observer
            public final void onChanged(X value) {
                LiveData<Y> liveData2 = (LiveData) function.FlutterError(value);
                Object obj = this.liveData;
                if (obj == liveData2) {
                    return;
                }
                if (obj != null) {
                    MediatorLiveData<Y> mediatorLiveData2 = mediatorLiveData;
                    Intrinsics.checkNotNull(obj);
                    mediatorLiveData2.removeSource(obj);
                }
                this.liveData = liveData2;
                if (liveData2 != 0) {
                    MediatorLiveData<Y> mediatorLiveData22 = mediatorLiveData;
                    Intrinsics.checkNotNull(liveData2);
                    final MediatorLiveData<Y> mediatorLiveData3 = mediatorLiveData;
                    mediatorLiveData22.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Y, Unit>() { // from class: androidx.lifecycle.Transformations$switchMap$2$onChanged$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Unit invoke(Object obj2) {
                            invoke2(obj2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Y y) {
                            mediatorLiveData3.setValue(y);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    }));
                }
            }

            public final void setLiveData(LiveData<Y> liveData2) {
                this.liveData = liveData2;
            }

            public final LiveData<Y> getLiveData() {
                return this.liveData;
            }
        });
        return mediatorLiveData2;
    }

    public static final <X> LiveData<X> distinctUntilChanged(LiveData<X> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (liveData.isInitialized()) {
            mediatorLiveData.setValue(liveData.getValue());
            booleanRef.element = false;
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<X, Unit>() { // from class: androidx.lifecycle.Transformations.distinctUntilChanged.1
            final /* synthetic */ Ref.BooleanRef $firstTime;
            final /* synthetic */ MediatorLiveData<X> $outputLiveData;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke */
            public final void invoke2(X x2) {
                X value = mediatorLiveData.getValue();
                if (booleanRef.element || ((value == null && x2 != null) || !(value == null || Intrinsics.areEqual(value, x2)))) {
                    booleanRef.element = false;
                    mediatorLiveData.setValue(x2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MediatorLiveData<X> mediatorLiveData2, Ref.BooleanRef booleanRef2) {
                super(1);
                mediatorLiveData = mediatorLiveData2;
                booleanRef = booleanRef2;
            }
        }));
        return mediatorLiveData2;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.Transformations$distinctUntilChanged$1 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\n\u0010\u0001\u001a\u0006*\u00028\u00008\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {CoreConstants.Wrapper.Type.XAMARIN, "value", "", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1<X> extends Lambda implements Function1<X, Unit> {
        final /* synthetic */ Ref.BooleanRef $firstTime;
        final /* synthetic */ MediatorLiveData<X> $outputLiveData;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke */
        public final void invoke2(X x2) {
            X value = mediatorLiveData.getValue();
            if (booleanRef.element || ((value == null && x2 != null) || !(value == null || Intrinsics.areEqual(value, x2)))) {
                booleanRef.element = false;
                mediatorLiveData.setValue(x2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MediatorLiveData<X> mediatorLiveData2, Ref.BooleanRef booleanRef2) {
            super(1);
            mediatorLiveData = mediatorLiveData2;
            booleanRef = booleanRef2;
        }
    }
}
