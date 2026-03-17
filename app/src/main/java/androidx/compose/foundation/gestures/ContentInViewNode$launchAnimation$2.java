package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ContentInViewNode.kt", FlutterError = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {190}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ContentInViewNode$launchAnimation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    final /* synthetic */ ContentInViewNode ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        CancellationException cancellationException = null;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Job jobColorUtilsCompanion = JobKt.ColorUtilsCompanion(((CoroutineScope) this.ColorUtils).getCoroutineContext());
                    this.ColorUtilsCompanion.WakelockPlusApiCodec = true;
                    this.IsEnabledMessageCompanion = 1;
                    if (this.ColorUtilsCompanion.IsEnabledMessageCompanion.ColorUtilsCompanion(MutatePriority.Default, new AnonymousClass1(this.ColorUtilsCompanion, jobColorUtilsCompanion, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = this.ColorUtilsCompanion.WakelockPlusApi;
                IntRange intRange = new IntRange(0, bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.ColorUtils - 1);
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        CancellableContinuation<Unit> cancellableContinuationColorUtilsCompanion = bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.IsEnabledMessage[first].ColorUtilsCompanion();
                        Unit unit = Unit.INSTANCE;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuationColorUtilsCompanion.resumeWith(Result.m1872constructorimpl(unit));
                        if (first == last) {
                            break;
                        }
                        first++;
                    }
                }
                bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.FlutterError();
                this.ColorUtilsCompanion.WakelockPlusApiCodec = false;
                this.ColorUtilsCompanion.WakelockPlusApi.ColorUtilsCompanion(null);
                this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                cancellationException = e;
                throw cancellationException;
            }
        } catch (Throwable th) {
            this.ColorUtilsCompanion.WakelockPlusApiCodec = false;
            this.ColorUtilsCompanion.WakelockPlusApi.ColorUtilsCompanion(cancellationException);
            this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ContentInViewNode.kt", FlutterError = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {195}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        private /* synthetic */ Object ColorUtilsCompanion;
        final /* synthetic */ ContentInViewNode FlutterError;
        final /* synthetic */ Job IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ScrollScope scrollScope = (ScrollScope) this.ColorUtilsCompanion;
                this.FlutterError.WakelockPlusApiCompanion.FlutterError = ContentInViewNode.ColorUtilsCompanion(this.FlutterError);
                UpdatableAnimationState updatableAnimationState = this.FlutterError.WakelockPlusApiCompanion;
                final ContentInViewNode contentInViewNode = this.FlutterError;
                final Job job = this.IsEnabledMessageCompanion;
                Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Float f) {
                        ColorUtilsCompanion(f.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(float f) {
                        float f2 = contentInViewNode.FlutterError ? 1.0f : -1.0f;
                        float fIsEnabledMessageCompanion = f2 * scrollScope.IsEnabledMessageCompanion(f2 * f);
                        if (Math.abs(fIsEnabledMessageCompanion) < Math.abs(f)) {
                            Job job2 = job;
                            StringBuilder sb = new StringBuilder("Scroll animation cancelled because scroll was not consumed (");
                            sb.append(fIsEnabledMessageCompanion);
                            sb.append(" < ");
                            sb.append(f);
                            sb.append(')');
                            JobKt__JobKt.IsEnabledMessage$default(job2, sb.toString(), null, 2, null);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                final ContentInViewNode contentInViewNode2 = this.FlutterError;
                this.ColorUtils = 1;
                if (updatableAnimationState.IsEnabledMessageCompanion(function1, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        FlutterError();
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError() {
                        Rect rectIsEnabledMessageCompanion;
                        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode2.WakelockPlusApi;
                        ContentInViewNode contentInViewNode3 = contentInViewNode2;
                        while (bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.ColorUtils != 0) {
                            MutableVector mutableVector = bringIntoViewRequestPriorityQueue.ColorUtilsCompanion;
                            if (mutableVector.ColorUtils != 0) {
                                Rect rectInvoke = ((ContentInViewNode.Request) mutableVector.IsEnabledMessage[mutableVector.ColorUtils - 1]).IsEnabledMessage().invoke();
                                if (rectInvoke != null && !contentInViewNode3.FlutterError(rectInvoke, contentInViewNode3.ToggleMessageCompanion)) {
                                    break;
                                }
                                CancellableContinuation<Unit> cancellableContinuationColorUtilsCompanion = ((ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.IsEnabledMessage(bringIntoViewRequestPriorityQueue.ColorUtilsCompanion.ColorUtils - 1)).ColorUtilsCompanion();
                                Unit unit = Unit.INSTANCE;
                                Result.Companion companion = Result.INSTANCE;
                                cancellableContinuationColorUtilsCompanion.resumeWith(Result.m1872constructorimpl(unit));
                            } else {
                                throw new NoSuchElementException("MutableVector is empty.");
                            }
                        }
                        if (contentInViewNode2.WakelockPlusApiCompanionExternalSyntheticLambda1 && (rectIsEnabledMessageCompanion = contentInViewNode2.IsEnabledMessageCompanion()) != null) {
                            ContentInViewNode contentInViewNode4 = contentInViewNode2;
                            if (contentInViewNode4.FlutterError(rectIsEnabledMessageCompanion, contentInViewNode4.ToggleMessageCompanion)) {
                                contentInViewNode2.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
                            }
                        }
                        contentInViewNode2.WakelockPlusApiCompanion.FlutterError = ContentInViewNode.ColorUtilsCompanion(contentInViewNode2);
                    }

                    {
                        super(0);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.FlutterError, this.IsEnabledMessageCompanion, continuation);
            anonymousClass1.ColorUtilsCompanion = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ContentInViewNode contentInViewNode, Job job, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.FlutterError = contentInViewNode;
            this.IsEnabledMessageCompanion = job;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContentInViewNode$launchAnimation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContentInViewNode$launchAnimation$2 contentInViewNode$launchAnimation$2 = new ContentInViewNode$launchAnimation$2(this.ColorUtilsCompanion, continuation);
        contentInViewNode$launchAnimation$2.ColorUtils = obj;
        return contentInViewNode$launchAnimation$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContentInViewNode$launchAnimation$2(ContentInViewNode contentInViewNode, Continuation<? super ContentInViewNode$launchAnimation$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = contentInViewNode;
    }
}
