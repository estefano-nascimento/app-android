package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FontListFontFamilyTypefaceAdapter.kt", FlutterError = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {117}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FontListFontFamilyTypefaceAdapter$preload$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontListFontFamilyTypefaceAdapter ColorUtils;
    final /* synthetic */ List<Font> ColorUtilsCompanion;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ PlatformFontLoader IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage;
            List<Font> list = this.ColorUtilsCompanion;
            HashSet hashSet = new HashSet(list.size());
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Font font = list.get(i2);
                if (hashSet.add(font)) {
                    arrayList.add(font);
                }
            }
            ArrayList arrayList2 = arrayList;
            FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = this.ColorUtils;
            PlatformFontLoader platformFontLoader = this.IsEnabledMessageCompanion;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new FontListFontFamilyTypefaceAdapter$preload$3$2$1(fontListFontFamilyTypefaceAdapter, (Font) arrayList2.get(i3), platformFontLoader, null), 3, null));
            }
            this.FlutterError = 1;
            if (AwaitKt.ColorUtils(arrayList3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FontListFontFamilyTypefaceAdapter$preload$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FontListFontFamilyTypefaceAdapter$preload$3 fontListFontFamilyTypefaceAdapter$preload$3 = new FontListFontFamilyTypefaceAdapter$preload$3(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
        fontListFontFamilyTypefaceAdapter$preload$3.IsEnabledMessage = obj;
        return fontListFontFamilyTypefaceAdapter$preload$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FontListFontFamilyTypefaceAdapter$preload$3(List<Font> list, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontLoader platformFontLoader, Continuation<? super FontListFontFamilyTypefaceAdapter$preload$3> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = list;
        this.ColorUtils = fontListFontFamilyTypefaceAdapter;
        this.IsEnabledMessageCompanion = platformFontLoader;
    }
}
