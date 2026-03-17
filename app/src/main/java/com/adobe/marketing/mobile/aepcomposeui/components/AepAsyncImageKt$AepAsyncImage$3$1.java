package com.adobe.marketing.mobile.aepcomposeui.components;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.adobe.marketing.mobile.messaging.ContentCardImageManager;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AepAsyncImage.kt", FlutterError = "com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt$AepAsyncImage$3$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AepAsyncImageKt$AepAsyncImage$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $imageBitmap$delegate;
    final /* synthetic */ String $imageUrl;
    final /* synthetic */ MutableState<Boolean> $isLoading$delegate;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function1<Bitmap, Unit> $onSuccess;
    int label;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AepAsyncImageKt$AepAsyncImage$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AepAsyncImageKt$AepAsyncImage$3$1(this.$imageUrl, this.$isLoading$delegate, this.$onSuccess, this.$imageBitmap$delegate, this.$onError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AepAsyncImageKt$AepAsyncImage$3$1(String str, MutableState<Boolean> mutableState, Function1<? super Bitmap, Unit> function1, MutableState<Bitmap> mutableState2, Function1<? super Throwable, Unit> function12, Continuation<? super AepAsyncImageKt$AepAsyncImage$3$1> continuation) {
        super(2, continuation);
        this.$imageUrl = str;
        this.$isLoading$delegate = mutableState;
        this.$onSuccess = function1;
        this.$imageBitmap$delegate = mutableState2;
        this.$onError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$imageUrl;
            if (str == null || StringsKt.isBlank(str)) {
                AepAsyncImageKt.AepAsyncImage$lambda$5(this.$isLoading$delegate, false);
                return Unit.INSTANCE;
            }
            ContentCardImageManager contentCardImageManager = ContentCardImageManager.INSTANCE;
            String str2 = this.$imageUrl;
            final Function1<Bitmap, Unit> function1 = this.$onSuccess;
            final MutableState<Bitmap> mutableState = this.$imageBitmap$delegate;
            final MutableState<Boolean> mutableState2 = this.$isLoading$delegate;
            final Function1<Throwable, Unit> function12 = this.$onError;
            ContentCardImageManager.getContentCardImageBitmap$messaging_phoneRelease$default(contentCardImageManager, str2, null, new Function1<Result<? extends Bitmap>, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepAsyncImageKt$AepAsyncImage$3$1.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Result<? extends Bitmap> result) {
                    m475invoke(result.getValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m475invoke(Object obj2) {
                    Function1<Bitmap, Unit> function13 = function1;
                    MutableState<Bitmap> mutableState3 = mutableState;
                    MutableState<Boolean> mutableState4 = mutableState2;
                    if (Result.m1879isSuccessimpl(obj2)) {
                        Bitmap bitmap = (Bitmap) obj2;
                        mutableState3.IsEnabledMessage(bitmap);
                        AepAsyncImageKt.AepAsyncImage$lambda$5(mutableState4, false);
                        function13.invoke(bitmap);
                    }
                    Function1<Throwable, Unit> function14 = function12;
                    MutableState<Boolean> mutableState5 = mutableState2;
                    Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(obj2);
                    if (thM1875exceptionOrNullimpl != null) {
                        AepAsyncImageKt.AepAsyncImage$lambda$5(mutableState5, false);
                        function14.invoke(thM1875exceptionOrNullimpl);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            }, 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
