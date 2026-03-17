package io.ktor.client.request.forms;

import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.ByteReadPacketExtensionsKt;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.PacketJVMKt;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001a\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t\"\u0006\u0012\u0002\b\u00030\n¢\u0006\u0004\b\u0007\u0010\f\u001a]\u0010\u0015\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0019\b\u0004\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0004 \u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a_\u0010\u0015\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0005 \u0001¢\u0006\u0004\b\u0015\u0010\u001a\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lkotlin/Function1;", "Lio/ktor/client/request/forms/FormBuilder;", "", "Lkotlin/ExtensionFunctionType;", "block", "", "Lio/ktor/http/content/PartData;", "formData", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "Lio/ktor/client/request/forms/FormPart;", "values", "([Lio/ktor/client/request/forms/FormPart;)Ljava/util/List;", "", Constants.KEY, "Lio/ktor/http/Headers;", "headers", "", ContentDisposition.Parameters.Size, "Lio/ktor/utils/io/core/BytePacketBuilder;", "bodyBuilder", "append", "(Lio/ktor/client/request/forms/FormBuilder;Ljava/lang/String;Lio/ktor/http/Headers;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", ContentDisposition.Parameters.FileName, "Lio/ktor/http/ContentType;", "contentType", "(Lio/ktor/client/request/forms/FormBuilder;Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/ContentType;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 4, 1})
public final class FormDslKt {
    public static final List<PartData> formData(FormPart<?>... formPartArr) {
        PartData binaryItem;
        Intrinsics.checkNotNullParameter(formPartArr, "");
        ArrayList arrayList = new ArrayList();
        for (FormPart<?> formPart : formPartArr) {
            String key = formPart.getKey();
            final Object objComponent2 = formPart.component2();
            Headers headers = formPart.getHeaders();
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            String contentDisposition = HttpHeaders.INSTANCE.getContentDisposition();
            StringBuilder sb = new StringBuilder("form-data; name=");
            sb.append(HeaderValueWithParametersKt.escapeIfNeeded(key));
            headersBuilder.append(contentDisposition, sb.toString());
            headersBuilder.appendAll(headers);
            if (objComponent2 instanceof String) {
                binaryItem = new PartData.FormItem((String) objComponent2, new Function0<Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof Number) {
                binaryItem = new PartData.FormItem(objComponent2.toString(), new Function0<Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof byte[]) {
                headersBuilder.append(HttpHeaders.INSTANCE.getContentLength(), String.valueOf(((byte[]) objComponent2).length));
                binaryItem = new PartData.BinaryItem(new Function0<Input>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$3
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Input invoke() {
                        final byte[] bArr = (byte[]) objComponent2;
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, bArr.length);
                        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "");
                        return ByteReadPacketExtensionsKt.ByteReadPacket(byteBufferWrap, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$3$$special$$inlined$ByteReadPacket$1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(ByteBuffer byteBuffer) {
                                Intrinsics.checkNotNullParameter(byteBuffer, "");
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Unit invoke(ByteBuffer byteBuffer) {
                                invoke2(byteBuffer);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                }, new Function0<Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$4
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof ByteReadPacket) {
                headersBuilder.append(HttpHeaders.INSTANCE.getContentLength(), String.valueOf(((ByteReadPacket) objComponent2).getRemaining()));
                binaryItem = new PartData.BinaryItem(new Function0<Input>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$5
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Input invoke() {
                        return ((ByteReadPacket) objComponent2).copy();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                }, new Function0<Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$6
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ((ByteReadPacket) objComponent2).close();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                }, headersBuilder.build());
            } else if (objComponent2 instanceof InputProvider) {
                InputProvider inputProvider = (InputProvider) objComponent2;
                Long size = inputProvider.getSize();
                if (size != null) {
                    headersBuilder.append(HttpHeaders.INSTANCE.getContentLength(), String.valueOf(size.longValue()));
                }
                binaryItem = new PartData.BinaryItem(inputProvider.getBlock(), new Function0<Unit>() { // from class: io.ktor.client.request.forms.FormDslKt$formData$1$part$7
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, headersBuilder.build());
            } else {
                if (!(objComponent2 instanceof Input)) {
                    StringBuilder sb2 = new StringBuilder("Unknown form content type: ");
                    sb2.append(objComponent2);
                    throw new IllegalStateException(sb2.toString().toString());
                }
                StringBuilder sb3 = new StringBuilder("Can't use [Input] as part of form: ");
                sb3.append(objComponent2);
                sb3.append(". Consider using [InputProvider] instead.");
                throw new IllegalStateException(sb3.toString().toString());
            }
            arrayList.add(binaryItem);
        }
        return arrayList;
    }

    public static final List<PartData> formData(Function1<? super FormBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        FormBuilder formBuilder = new FormBuilder();
        function1.invoke(formBuilder);
        Object[] array = formBuilder.build$ktor_client_core().toArray(new FormPart[0]);
        if (array != null) {
            FormPart[] formPartArr = (FormPart[]) array;
            return formData((FormPart<?>[]) Arrays.copyOf(formPartArr, formPartArr.length));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static /* synthetic */ void append$default(FormBuilder formBuilder, String str, Headers headers, Long l, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            headers = Headers.INSTANCE.getEmpty();
        }
        if ((i & 4) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(formBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(headers, "");
        Intrinsics.checkNotNullParameter(function1, "");
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass2(function1)), headers));
    }

    public static final void append(FormBuilder formBuilder, String str, Headers headers, Long l, Function1<? super BytePacketBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(formBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(headers, "");
        Intrinsics.checkNotNullParameter(function1, "");
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass2(function1)), headers));
    }

    public static final void append(FormBuilder formBuilder, String str, String str2, ContentType contentType, Long l, Function1<? super BytePacketBuilder, Unit> function1) {
        Intrinsics.checkNotNullParameter(formBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(function1, "");
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        String contentDisposition = HttpHeaders.INSTANCE.getContentDisposition();
        StringBuilder sb = new StringBuilder("filename=");
        sb.append(HeaderValueWithParametersKt.escapeIfNeeded(str2));
        headersBuilder.set(contentDisposition, sb.toString());
        if (contentType != null) {
            headersBuilder.set(HttpHeaders.INSTANCE.getContentType(), contentType.toString());
        }
        formBuilder.append(new FormPart(str, new InputProvider(l, new AnonymousClass2(function1)), headersBuilder.build()));
    }

    /* JADX INFO: renamed from: io.ktor.client.request.forms.FormDslKt$append$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lio/ktor/utils/io/core/Input;", "invoke", "()Lio/ktor/utils/io/core/Input;"}, k = 3, mv = {1, 4, 1})
    public static final class AnonymousClass2 extends Lambda implements Function0<Input> {
        final /* synthetic */ Function1 $bodyBuilder;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Input invoke() {
            BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
            try {
                this.$bodyBuilder.invoke(BytePacketBuilder);
                return BytePacketBuilder.build();
            } catch (Throwable th) {
                BytePacketBuilder.release();
                throw th;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1) {
            super(0);
            this.$bodyBuilder = function1;
        }
    }
}
