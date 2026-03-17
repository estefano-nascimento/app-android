package com.auth0.android.request;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\u000b\f\r\u000e"}, d2 = {"Lcom/auth0/android/request/HttpMethod;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "DELETE", "GET", "PATCH", "POST", "Lcom/auth0/android/request/HttpMethod$GET;", "Lcom/auth0/android/request/HttpMethod$POST;", "Lcom/auth0/android/request/HttpMethod$PATCH;", "Lcom/auth0/android/request/HttpMethod$DELETE;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class HttpMethod {
    private HttpMethod() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/HttpMethod$GET;", "Lcom/auth0/android/request/HttpMethod;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class GET extends HttpMethod {
        public static final GET INSTANCE = new GET();

        private GET() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/HttpMethod$POST;", "Lcom/auth0/android/request/HttpMethod;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class POST extends HttpMethod {
        public static final POST INSTANCE = new POST();

        private POST() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/HttpMethod$PATCH;", "Lcom/auth0/android/request/HttpMethod;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PATCH extends HttpMethod {
        public static final PATCH INSTANCE = new PATCH();

        private PATCH() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/request/HttpMethod$DELETE;", "Lcom/auth0/android/request/HttpMethod;", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class DELETE extends HttpMethod {
        public static final DELETE INSTANCE = new DELETE();

        private DELETE() {
            super(null);
        }
    }

    public String toString() {
        if (Intrinsics.areEqual(this, GET.INSTANCE)) {
            return "GET";
        }
        if (Intrinsics.areEqual(this, POST.INSTANCE)) {
            return "POST";
        }
        if (Intrinsics.areEqual(this, PATCH.INSTANCE)) {
            return "PATCH";
        }
        if (Intrinsics.areEqual(this, DELETE.INSTANCE)) {
            return "DELETE";
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ HttpMethod(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
