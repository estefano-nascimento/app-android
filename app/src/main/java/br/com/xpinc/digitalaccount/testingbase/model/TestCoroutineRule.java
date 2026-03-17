package br.com.xpinc.digitalaccount.testingbase.model;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.test.TestBuildersKt;
import kotlinx.coroutines.test.TestCoroutineDispatcher;
import kotlinx.coroutines.test.TestCoroutineScope;
import kotlinx.coroutines.test.TestCoroutineScopeKt;
import kotlinx.coroutines.test.TestDispatchers;
import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ4\u0010\u0011\u001a\u00020\u00122'\u0010\u0013\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lbr/com/xpinc/digitalaccount/testingbase/model/TestCoroutineRule;", "Lorg/junit/rules/TestRule;", "<init>", "()V", "testDispatcher", "Lkotlinx/coroutines/test/TestCoroutineDispatcher;", "testCoroutineScope", "Lkotlinx/coroutines/test/TestCoroutineScope;", "apply", "Lorg/junit/runners/model/Statement;", TtmlNode.RUBY_BASE, "description", "Lorg/junit/runner/Description;", "advanceTimeBy", "", "time", "advanceUntilIdle", "runBlockingTest", "", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)V", "testingBase"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TestCoroutineRule implements TestRule {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final TestCoroutineScope testCoroutineScope;
    private final TestCoroutineDispatcher testDispatcher;

    public TestCoroutineRule() {
        CoroutineContext testCoroutineDispatcher = new TestCoroutineDispatcher();
        this.testDispatcher = testCoroutineDispatcher;
        this.testCoroutineScope = TestCoroutineScopeKt.TestCoroutineScope(testCoroutineDispatcher);
    }

    public static final /* synthetic */ TestCoroutineScope access$getTestCoroutineScope$p(TestCoroutineRule testCoroutineRule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TestCoroutineScope testCoroutineScope = testCoroutineRule.testCoroutineScope;
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        int i6 = i2 + 21;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return testCoroutineScope;
    }

    public static final /* synthetic */ TestCoroutineDispatcher access$getTestDispatcher$p(TestCoroutineRule testCoroutineRule) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        TestCoroutineDispatcher testCoroutineDispatcher = testCoroutineRule.testDispatcher;
        if (i4 != 0) {
            int i5 = 97 / 0;
        }
        int i6 = i3 + 31;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return testCoroutineDispatcher;
        }
        throw null;
    }

    public final Statement apply(final Statement base, Description description) {
        int i = 2 % 2;
        Statement statement = new Statement() { // from class: br.com.xpinc.digitalaccount.testingbase.model.TestCoroutineRule.apply.1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            public final void evaluate() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TestDispatchers.setMain(Dispatchers.INSTANCE, TestCoroutineRule.access$getTestDispatcher$p(TestCoroutineRule.this));
                Statement statement2 = base;
                if (statement2 != null) {
                    int i5 = ColorUtilsCompanion + 21;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    statement2.evaluate();
                }
                TestDispatchers.resetMain(Dispatchers.INSTANCE);
                TestCoroutineRule.access$getTestCoroutineScope$p(TestCoroutineRule.this).cleanupTestCoroutines();
            }
        };
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return statement;
        }
        throw null;
    }

    public final long advanceTimeBy(long time) {
        long jAdvanceTimeBy;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            jAdvanceTimeBy = this.testCoroutineScope.advanceTimeBy(time);
            int i3 = 91 / 0;
        } else {
            jAdvanceTimeBy = this.testCoroutineScope.advanceTimeBy(time);
        }
        int i4 = IsEnabledMessage + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return jAdvanceTimeBy;
    }

    public final long advanceUntilIdle() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long jAdvanceUntilIdle = this.testCoroutineScope.advanceUntilIdle();
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return jAdvanceUntilIdle;
        }
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.digitalaccount.testingbase.model.TestCoroutineRule$runBlockingTest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/test/TestCoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TestCoroutineRule.kt", FlutterError = "br.com.xpinc.digitalaccount.testingbase.model.TestCoroutineRule$runBlockingTest$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {42}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03441 extends SuspendLambda implements Function2<TestCoroutineScope, Continuation<? super Unit>, Object> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        final /* synthetic */ Function2<TestCoroutineScope, Continuation<? super Unit>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = 2 % 2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                TestCoroutineScope testCoroutineScope = (TestCoroutineScope) this.L$0;
                Function2<TestCoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                this.label = 1;
                if (function2.invoke(testCoroutineScope, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = FlutterError + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ResultKt.throwOnFailure(obj);
            }
            Unit unit = Unit.INSTANCE;
            int i5 = IsEnabledMessageCompanion + 17;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return unit;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(TestCoroutineScope testCoroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objInvokeSuspend = ((C03441) create(testCoroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return objInvokeSuspend;
            }
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(TestCoroutineScope testCoroutineScope, Continuation<? super Unit> continuation) {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objInvoke2 = invoke2(testCoroutineScope, continuation);
            int i4 = IsEnabledMessageCompanion + 43;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return objInvoke2;
            }
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int i = 2 % 2;
            C03441 c03441 = new C03441(this.$block, continuation);
            c03441.L$0 = obj;
            C03441 c034412 = c03441;
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return c034412;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03441(Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C03441> continuation) {
            super(2, continuation);
            this.$block = function2;
        }
    }

    public final void runBlockingTest(Function2<? super TestCoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(block, "");
        TestBuildersKt.runBlockingTest(this.testCoroutineScope, new C03441(block, null));
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }
}
