package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r*(\b\u0002\u0010\u0010\"\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000f2\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000f"}, d2 = {"", "E", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/Class;", "", "IsEnabledMessage", "(Ljava/lang/Class;I)I", "Lkotlinx/coroutines/internal/CtorCache;", "Lkotlinx/coroutines/internal/CtorCache;", "ColorUtils", "FlutterError", "I", "ColorUtilsCompanion", "Lkotlin/Function1;", "Ctor"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExceptionsConstructorKt {
    private static final int FlutterError = IsEnabledMessage(Throwable.class, -1);
    private static final CtorCache IsEnabledMessage;

    static {
        WeakMapCtorCache weakMapCtorCache;
        try {
            weakMapCtorCache = FastServiceLoaderKt.IsEnabledMessageCompanion() ? WeakMapCtorCache.INSTANCE : ClassValueCtorCache.INSTANCE;
        } catch (Throwable unused) {
            weakMapCtorCache = WeakMapCtorCache.INSTANCE;
        }
        IsEnabledMessage = weakMapCtorCache;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E extends Throwable> E IsEnabledMessageCompanion(E e) {
        Object objM1872constructorimpl;
        if (e instanceof CopyableThrowable) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(((CopyableThrowable) e).createCopy());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = null;
            }
            return (E) objM1872constructorimpl;
        }
        return (E) IsEnabledMessage.IsEnabledMessageCompanion(e.getClass()).invoke(e);
    }

    private static final int IsEnabledMessage(Class<?> cls, int i) {
        Object objM1872constructorimpl;
        JvmClassMappingKt.getKotlinClass(cls);
        try {
            Result.Companion companion = Result.INSTANCE;
            int i2 = 0;
            do {
                int length = cls.getDeclaredFields().length;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    if (!Modifier.isStatic(r2[i4].getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
            } while (cls != null);
            objM1872constructorimpl = Result.m1872constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            objM1872constructorimpl = Integer.valueOf(i);
        }
        return ((Number) objM1872constructorimpl).intValue();
    }

    public static final /* synthetic */ Function1 ColorUtils(Class cls) {
        Object next;
        Function1 function1;
        Pair pair;
        ExceptionsConstructorKt$createConstructor$nullResult$1 exceptionsConstructorKt$createConstructor$nullResult$1 = new Function1() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$nullResult$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable th) {
                return null;
            }
        };
        if (FlutterError != IsEnabledMessage(cls, 0)) {
            return exceptionsConstructorKt$createConstructor$nullResult$1;
        }
        Constructor<?>[] constructors = cls.getConstructors();
        ArrayList arrayList = new ArrayList(constructors.length);
        int length = constructors.length;
        int i = 0;
        while (true) {
            next = null;
            if (i >= length) {
                break;
            }
            final Constructor<?> constructor = constructors[i];
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                final Function1<Throwable, Throwable> function12 = new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$4
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                    public final Throwable invoke(Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                        Object objNewInstance = constructor.newInstance(new Object[0]);
                        Intrinsics.checkNotNull(objNewInstance, "");
                        Throwable th2 = (Throwable) objNewInstance;
                        th2.initCause(th);
                        return th2;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                pair = TuplesKt.to(new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                    public final Throwable invoke(Throwable th) {
                        Object objM1872constructorimpl;
                        Function1<Throwable, Throwable> function13 = function12;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Throwable thInvoke = function13.invoke(th);
                            if (!Intrinsics.areEqual(th.getMessage(), thInvoke.getMessage()) && !Intrinsics.areEqual(thInvoke.getMessage(), th.toString())) {
                                thInvoke = null;
                            }
                            objM1872constructorimpl = Result.m1872constructorimpl(thInvoke);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
                        }
                        return (Throwable) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                }, 0);
            } else if (length2 == 1) {
                Class<?> cls2 = parameterTypes[0];
                if (Intrinsics.areEqual(cls2, String.class)) {
                    final Function1<Throwable, Throwable> function13 = new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th.getMessage());
                            Intrinsics.checkNotNull(objNewInstance, "");
                            Throwable th2 = (Throwable) objNewInstance;
                            th2.initCause(th);
                            return th2;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    pair = TuplesKt.to(new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) {
                            Object objM1872constructorimpl;
                            Function1<Throwable, Throwable> function132 = function13;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Throwable thInvoke = function132.invoke(th);
                                if (!Intrinsics.areEqual(th.getMessage(), thInvoke.getMessage()) && !Intrinsics.areEqual(thInvoke.getMessage(), th.toString())) {
                                    thInvoke = null;
                                }
                                objM1872constructorimpl = Result.m1872constructorimpl(thInvoke);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
                            }
                            return (Throwable) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }
                    }, 2);
                } else if (Intrinsics.areEqual(cls2, Throwable.class)) {
                    final Function1<Throwable, Throwable> function14 = new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th);
                            Intrinsics.checkNotNull(objNewInstance, "");
                            return (Throwable) objNewInstance;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    pair = TuplesKt.to(new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) {
                            Object objM1872constructorimpl;
                            Function1<Throwable, Throwable> function132 = function14;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Throwable thInvoke = function132.invoke(th);
                                if (!Intrinsics.areEqual(th.getMessage(), thInvoke.getMessage()) && !Intrinsics.areEqual(thInvoke.getMessage(), th.toString())) {
                                    thInvoke = null;
                                }
                                objM1872constructorimpl = Result.m1872constructorimpl(thInvoke);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
                            }
                            return (Throwable) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }
                    }, 1);
                } else {
                    pair = TuplesKt.to(null, -1);
                }
            } else if (length2 == 2) {
                if (Intrinsics.areEqual(parameterTypes[0], String.class) && Intrinsics.areEqual(parameterTypes[1], Throwable.class)) {
                    final Function1<Throwable, Throwable> function15 = new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$createConstructor$1$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                            Object objNewInstance = constructor.newInstance(th.getMessage(), th);
                            Intrinsics.checkNotNull(objNewInstance, "");
                            return (Throwable) objNewInstance;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    pair = TuplesKt.to(new Function1<Throwable, Throwable>() { // from class: kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final Throwable invoke(Throwable th) {
                            Object objM1872constructorimpl;
                            Function1<Throwable, Throwable> function132 = function15;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Throwable thInvoke = function132.invoke(th);
                                if (!Intrinsics.areEqual(th.getMessage(), thInvoke.getMessage()) && !Intrinsics.areEqual(thInvoke.getMessage(), th.toString())) {
                                    thInvoke = null;
                                }
                                objM1872constructorimpl = Result.m1872constructorimpl(thInvoke);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
                            }
                            return (Throwable) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }
                    }, 3);
                } else {
                    pair = TuplesKt.to(null, -1);
                }
            } else {
                pair = TuplesKt.to(null, -1);
            }
            arrayList.add(pair);
            i++;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Pair) next).getSecond()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Pair) next2).getSecond()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        Pair pair2 = (Pair) next;
        return (pair2 == null || (function1 = (Function1) pair2.getFirst()) == null) ? exceptionsConstructorKt$createConstructor$nullResult$1 : function1;
    }
}
