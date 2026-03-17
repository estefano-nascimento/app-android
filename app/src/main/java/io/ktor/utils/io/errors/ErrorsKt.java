package io.ktor.utils.io.errors;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.utils.io.core.Buffer;
import io.ktor.utils.io.core.internal.RequireFailureCapture;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001d\u0010\u0001\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0005\u001a/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0002"}, d2 = {"", "TODO_ERROR", "()Ljava/lang/Void;", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "(Ljava/lang/Object;)Ljava/lang/Void;", "Lio/ktor/utils/io/core/Buffer;", FirebaseAnalytics.Param.DESTINATION, "", "offset", "min", "max", "", "checkPeekTo", "(Lio/ktor/utils/io/core/Buffer;III)V", "incompatibleVersionError"}, k = 2, mv = {1, 4, 1})
public final class ErrorsKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Not implemented.")
    public static final <R> Void TODO_ERROR(R r) {
        StringBuilder sb = new StringBuilder("Not implemented. Value is ");
        sb.append(r);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("An operation is not implemented: ");
        sb2.append(string);
        throw new NotImplementedError(sb2.toString());
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Not implemented.")
    public static final Void TODO_ERROR() {
        throw new NotImplementedError("An operation is not implemented: Not implemented.");
    }

    public static final Void incompatibleVersionError() {
        throw new Error("This API is no longer supported. Please downgrade kotlinx-io or recompile your project/dependencies with new kotlinx-io.");
    }

    public static final void checkPeekTo(final Buffer buffer, final int i, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(buffer, "");
        if (i < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.errors.ErrorsKt$checkPeekTo$$inlined$require$1
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("offset shouldn't be negative: ");
                    sb.append(i);
                    sb.append('.');
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 < 0) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.errors.ErrorsKt$checkPeekTo$$inlined$require$2
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("min shouldn't be negative: ");
                    sb.append(i2);
                    sb.append('.');
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i3 < i2) {
            new RequireFailureCapture() { // from class: io.ktor.utils.io.errors.ErrorsKt$checkPeekTo$$inlined$require$3
                @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
                public final Void doFail() {
                    StringBuilder sb = new StringBuilder("max should't be less than min: max = ");
                    sb.append(i3);
                    sb.append(", min = ");
                    sb.append(i2);
                    sb.append('.');
                    throw new IllegalArgumentException(sb.toString());
                }
            }.doFail();
            throw new KotlinNothingValueException();
        }
        if (i2 <= buffer.getLimit() - buffer.getWritePosition()) {
            return;
        }
        new RequireFailureCapture() { // from class: io.ktor.utils.io.errors.ErrorsKt$checkPeekTo$$inlined$require$4
            @Override // io.ktor.utils.io.core.internal.RequireFailureCapture
            public final Void doFail() {
                StringBuilder sb = new StringBuilder("Not enough free space in the destination buffer to write the specified minimum number of bytes: min = ");
                sb.append(i2);
                sb.append(", free = ");
                Buffer buffer2 = buffer;
                sb.append(buffer2.getLimit() - buffer2.getWritePosition());
                sb.append('.');
                throw new IllegalArgumentException(sb.toString());
            }
        }.doFail();
        throw new KotlinNothingValueException();
    }
}
