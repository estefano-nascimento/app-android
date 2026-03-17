package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\n2\u001e\u0010\u000b\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0004\u0012\u00020\n0\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00110\b0\u00070\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0010R)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00148\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R1\u0010\u0017\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00110\b0\u00070\u000e8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R)\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00198\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardUIProvider;", "Lcom/adobe/marketing/mobile/aepcomposeui/contentprovider/AepUIContentProvider;", "Lcom/adobe/marketing/mobile/messaging/Surface;", "surface", "<init>", "(Lcom/adobe/marketing/mobile/messaging/Surface;)V", "Lkotlin/Function1;", "Lkotlin/Result;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "", "completion", "getAepUITemplateList", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/Flow;", "getContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "getContentCardUI", "refreshContent", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_contentFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "aepUiFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/StateFlow;", "contentFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/adobe/marketing/mobile/messaging/Surface;", "getSurface", "()Lcom/adobe/marketing/mobile/messaging/Surface;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardUIProvider implements AepUIContentProvider {
    private static final String SELF_TAG = "ContentCardUIProvider";
    private final MutableStateFlow<Result<List<AepUITemplate>>> _contentFlow;
    private final Flow<Result<List<AepUI<?, ?>>>> aepUiFlow;
    private final StateFlow<Result<List<AepUITemplate>>> contentFlow;
    private final Surface surface;
    public static final int $stable = 8;

    public ContentCardUIProvider(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "");
        this.surface = surface;
        Result.Companion companion = Result.INSTANCE;
        MutableStateFlow<Result<List<AepUITemplate>>> mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(Result.m1871boximpl(Result.m1872constructorimpl(CollectionsKt.emptyList())));
        this._contentFlow = mutableStateFlowIsEnabledMessage;
        this.contentFlow = mutableStateFlowIsEnabledMessage;
        final MutableStateFlow<Result<List<AepUITemplate>>> mutableStateFlow = mutableStateFlowIsEnabledMessage;
        this.aepUiFlow = (Flow) new Flow<Result<? extends List<? extends AepUI<?, ?>>>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Result<? extends List<? extends AepUI<?, ?>>>> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 5, 1}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r8
                        com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2$1 r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r8 = r0.label
                        int r8 = r8 + r2
                        r0.label = r8
                        goto L19
                    L14:
                        com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2$1 r0 = new com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L19:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r8)
                        goto L83
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        kotlin.ResultKt.throwOnFailure(r8)
                        kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.Result r7 = (kotlin.Result) r7
                        java.lang.Object r7 = r7.getValue()
                        boolean r2 = kotlin.Result.m1879isSuccessimpl(r7)
                        if (r2 == 0) goto L72
                        kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
                        java.util.List r7 = (java.util.List) r7
                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.Collection r2 = (java.util.Collection) r2
                        java.util.Iterator r7 = r7.iterator()
                    L57:
                        boolean r4 = r7.hasNext()
                        if (r4 == 0) goto L6f
                        java.lang.Object r4 = r7.next()
                        com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate r4 = (com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate) r4
                        com.adobe.marketing.mobile.messaging.ContentCardSchemaDataUtils r5 = com.adobe.marketing.mobile.messaging.ContentCardSchemaDataUtils.INSTANCE
                        com.adobe.marketing.mobile.aepcomposeui.AepUI r4 = r5.getAepUI$messaging_phoneRelease(r4)
                        if (r4 == 0) goto L57
                        r2.add(r4)
                        goto L57
                    L6f:
                        r7 = r2
                        java.util.List r7 = (java.util.List) r7
                    L72:
                        java.lang.Object r7 = kotlin.Result.m1872constructorimpl(r7)
                        kotlin.Result r7 = kotlin.Result.m1871boximpl(r7)
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L83
                        return r1
                    L83:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "ContentCardUIProvider.kt", FlutterError = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {223}, ToggleMessage = {}, ToggleMessageCompanion = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getContentCardUI(kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends kotlin.Result<? extends java.util.List<? extends com.adobe.marketing.mobile.aepcomposeui.AepUI<?, ?>>>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adobe.marketing.mobile.messaging.ContentCardUIProvider.C03551
            if (r0 == 0) goto L14
            r0 = r5
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1 r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider.C03551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 + r2
            r0.label = r5
            goto L19
        L14:
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1 r0 = new com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.getContent(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            r0 = r4
        L45:
            kotlinx.coroutines.flow.Flow<kotlin.Result<java.util.List<com.adobe.marketing.mobile.aepcomposeui.AepUI<?, ?>>>> r5 = r0.aepUiFlow
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getContentCardUI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    public final Object refreshContent(Continuation<? super Unit> continuation) {
        Object content = getContent(continuation);
        return content == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? content : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getContent(kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends kotlin.Result<? extends java.util.List<? extends com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate>>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.adobe.marketing.mobile.messaging.ContentCardUIProvider.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r5
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1 r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 + r2
            r0.label = r5
            goto L19
        L14:
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1 r0 = new com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1
            r0.<init>(r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$2 r5 = new com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$2
            r5.<init>()
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.getAepUITemplateList(r5, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            kotlinx.coroutines.flow.StateFlow<kotlin.Result<java.util.List<com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate>>> r5 = r0.contentFlow
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getContent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getAepUITemplateList(final Function1<? super Result<? extends List<? extends AepUITemplate>>, Unit> function1, Continuation<? super Unit> continuation) {
        final List listMutableListOf = CollectionsKt.mutableListOf(this.surface);
        Messaging.getPropositionsForSurfaces(listMutableListOf, new AdobeCallbackWithError<Map<Surface, ? extends List<? extends Proposition>>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getAepUITemplateList.2
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Map<Surface, ? extends List<? extends Proposition>> resultMap) {
                ArrayList arrayListEmptyList;
                AepUITemplate aepUITemplateBuildTemplate$messaging_phoneRelease;
                if (resultMap == null) {
                    Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function12 = function1;
                    Result.Companion companion = Result.INSTANCE;
                    StringBuilder sb = new StringBuilder("resultMap null for surfaces ");
                    sb.append(CollectionsKt.joinToString$default(listMutableListOf, ",", null, null, 0, null, null, 62, null));
                    function12.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Throwable(sb.toString())))));
                    return;
                }
                Log.debug(MessagingConstants.LOG_TAG, ContentCardUIProvider.SELF_TAG, "getPropositionsForSurfaces callback contained Null Map", new Object[0]);
                ArrayList arrayList = new ArrayList();
                List<? extends Proposition> list = resultMap.get(this.getSurface());
                if (list == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Proposition proposition : list) {
                        try {
                            aepUITemplateBuildTemplate$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.buildTemplate$messaging_phoneRelease(proposition);
                        } catch (IllegalArgumentException e) {
                            StringBuilder sb2 = new StringBuilder("Failed to build template: proposition ID : ");
                            sb2.append(proposition.getUniqueId());
                            sb2.append(' ');
                            sb2.append(e.getMessage());
                            Log.error(MessagingConstants.LOG_TAG, ContentCardUIProvider.SELF_TAG, sb2.toString(), new Object[0]);
                            String uniqueId = proposition.getUniqueId();
                            Intrinsics.checkNotNullExpressionValue(uniqueId, "");
                            arrayList.add(uniqueId);
                            aepUITemplateBuildTemplate$messaging_phoneRelease = null;
                        }
                        if (aepUITemplateBuildTemplate$messaging_phoneRelease != null) {
                            arrayList2.add(aepUITemplateBuildTemplate$messaging_phoneRelease);
                        }
                    }
                    arrayListEmptyList = arrayList2;
                }
                if (!arrayList.isEmpty()) {
                    Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function13 = function1;
                    Result.Companion companion2 = Result.INSTANCE;
                    StringBuilder sb3 = new StringBuilder("Failed to build template for propositions ");
                    sb3.append(CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
                    function13.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Throwable(sb3.toString())))));
                }
                Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function14 = function1;
                Result.Companion companion3 = Result.INSTANCE;
                function14.invoke(Result.m1871boximpl(Result.m1872constructorimpl(arrayListEmptyList)));
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public final void fail(AdobeError error) {
                Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function12 = function1;
                Result.Companion companion = Result.INSTANCE;
                StringBuilder sb = new StringBuilder("Failed to retrieve propositions for surface ");
                sb.append(CollectionsKt.joinToString$default(listMutableListOf, ",", null, null, 0, null, new Function1<Surface, CharSequence>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getAepUITemplateList$2$fail$1
                    @Override // kotlin.jvm.functions.Function1
                    public final CharSequence invoke(Surface surface) {
                        Intrinsics.checkNotNullParameter(surface, "");
                        String uri = surface.getUri();
                        Intrinsics.checkNotNullExpressionValue(uri, "");
                        return uri;
                    }
                }, 30, null));
                sb.append(" Adobe Error : ");
                sb.append(error != null ? error.getErrorName() : null);
                function12.invoke(Result.m1871boximpl(Result.m1872constructorimpl(ResultKt.createFailure(new Throwable(sb.toString())))));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(ColorUtils = "getContent", ColorUtilsCompanion = "ContentCardUIProvider.kt", FlutterError = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {80}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContent(this);
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(ColorUtils = "getContentCardUI", ColorUtilsCompanion = "ContentCardUIProvider.kt", FlutterError = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {58}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
    static final class C03551 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContentCardUI(this);
        }

        C03551(Continuation<? super C03551> continuation) {
            super(continuation);
        }
    }

    public final Surface getSurface() {
        return this.surface;
    }
}
