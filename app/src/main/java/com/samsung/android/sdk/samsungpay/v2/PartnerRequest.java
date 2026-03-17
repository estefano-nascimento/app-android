package com.samsung.android.sdk.samsungpay.v2;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.dynatrace.android.agent.Global;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;

/* JADX INFO: loaded from: classes2.dex */
public class PartnerRequest {
    private static Handler sMainThreadHandler = new Handler(Looper.getMainLooper());
    public Object callbackObj;
    public Object[] checkApiLevelParams;
    private ErrorCatcher mErrorCatcher;
    private RequestExecutor mRequestExecutor;
    public Object obj1;
    public Object obj2;
    public Object obj3;
    public int operation;
    public SpaySdk owner;
    private final String TAG = "SPAYSDK:PartnerRequest";
    public boolean needStub = true;
    public boolean checkDuplication = false;
    public String name = Global.UNKNOWN;
    public boolean isWatch = false;
    public SpaySdk.SdkApiLevel apiLevel = SpaySdk.SdkApiLevel.LEVEL_UNKNOWN;
    public boolean isCancelled = false;
    private PartnerRequestState mState = PartnerRequestState.NONE;

    /* JADX INFO: loaded from: classes5.dex */
    public interface ErrorCatcher {
        void onError(ErrorType errorType, int i, Bundle bundle);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum PartnerRequestState {
        NONE,
        PROCESSING,
        SESSION
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface RequestExecutor {
        void handleRequest(IInterface iInterface, PartnerRequest partnerRequest) throws ActivityNotFoundException, PackageManager.NameNotFoundException, RemoteException;
    }

    private void printErrorLog(ErrorType errorType, int i) {
    }

    public PartnerRequest(int i, Object obj) {
        this.operation = i;
        this.callbackObj = obj;
    }

    public PartnerRequest(int i, Object obj, Object obj2) {
        this.operation = i;
        this.obj1 = obj;
        this.callbackObj = obj2;
    }

    public PartnerRequest(int i, Object obj, Object obj2, Object obj3) {
        this.operation = i;
        this.obj1 = obj;
        this.obj2 = obj2;
        this.callbackObj = obj3;
    }

    public PartnerRequest(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.operation = i;
        this.obj1 = obj;
        this.obj2 = obj2;
        this.obj3 = obj3;
        this.callbackObj = obj4;
    }

    public boolean isPartnerRequestProcessing() {
        return this.mState == PartnerRequestState.PROCESSING;
    }

    public void execute(final StubBase stubBase) {
        if (this.mRequestExecutor != null) {
            Runnable runnable = new Runnable() { // from class: com.samsung.android.sdk.samsungpay.v2.PartnerRequest$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1262x2fcde0a9(stubBase);
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                sMainThreadHandler.post(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$execute$0$com-samsung-android-sdk-samsungpay-v2-PartnerRequest, reason: not valid java name */
    /* synthetic */ void m1262x2fcde0a9(StubBase stubBase) {
        try {
            IInterface stub = stubBase.getStub();
            if (stub == null && this.needStub) {
                throw new RemoteException();
            }
            setDefinedApiLevelToPartnerInfo();
            this.mRequestExecutor.handleRequest(stub, this);
        } catch (PackageManager.NameNotFoundException unused) {
            catchError(ErrorType.NAME_NOT_FOUND_EXCEPTION, SpaySdk.ERROR_INITIATION_FAIL, new Bundle());
            stubBase.nextRequest();
        } catch (RemoteException unused2) {
            catchError(ErrorType.REMOTE_EXCEPTION, SpaySdk.ERROR_INITIATION_FAIL, new Bundle());
            stubBase.nextRequest();
        } catch (Exception e) {
            e.printStackTrace();
            catchError(ErrorType.REMOTE_EXCEPTION, SpaySdk.ERROR_INITIATION_FAIL, new Bundle());
            stubBase.nextRequest();
        }
    }

    public void catchError(final ErrorType errorType, final int i, final Bundle bundle) {
        printErrorLog(errorType, i);
        if (this.mErrorCatcher != null) {
            sMainThreadHandler.post(new Runnable() { // from class: com.samsung.android.sdk.samsungpay.v2.PartnerRequest$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1261xd6929d96(errorType, i, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$catchError$1$com-samsung-android-sdk-samsungpay-v2-PartnerRequest, reason: not valid java name */
    /* synthetic */ void m1261xd6929d96(ErrorType errorType, int i, Bundle bundle) {
        this.mErrorCatcher.onError(errorType, i, bundle);
    }

    private void setDefinedApiLevelToPartnerInfo() {
        Bundle data = this.owner.partnerInfo.getData();
        if (data == null) {
            data = new Bundle();
            this.owner.partnerInfo.setData(data);
        }
        if (this.apiLevel != SpaySdk.SdkApiLevel.LEVEL_UNKNOWN) {
            data.putString(SpaySdk.PARTNER_SDK_API_LEVEL, this.apiLevel.getLevel());
            return;
        }
        throw new IllegalArgumentException("Api Level defined in manifest is empty");
    }

    public static class Builder {
        public static int IsEnabledMessage;
        public static int IsEnabledMessageCompanion;
        private PartnerRequest partnerRequest;

        public Builder(SpaySdk spaySdk, int i, Object obj) {
            PartnerRequest partnerRequest = new PartnerRequest(i, obj);
            this.partnerRequest = partnerRequest;
            partnerRequest.owner = spaySdk;
            if (spaySdk instanceof WatchManager) {
                this.partnerRequest.isWatch = true;
            }
        }

        public Builder setObj1(Object obj) {
            this.partnerRequest.obj1 = obj;
            return this;
        }

        public Builder setObj2(Object obj) {
            this.partnerRequest.obj2 = obj;
            return this;
        }

        public Builder setName(String str) {
            this.partnerRequest.name = str;
            return this;
        }

        public Builder checkApiLevelFor(Object... objArr) {
            this.partnerRequest.checkApiLevelParams = objArr;
            return this;
        }

        public Builder needStub(boolean z) {
            this.partnerRequest.needStub = z;
            return this;
        }

        public Builder checkDuplication(boolean z) {
            this.partnerRequest.checkDuplication = z;
            return this;
        }

        public Builder onError(ErrorCatcher errorCatcher) {
            this.partnerRequest.mErrorCatcher = errorCatcher;
            return this;
        }

        public Builder onExecute(RequestExecutor requestExecutor) {
            this.partnerRequest.mRequestExecutor = requestExecutor;
            return this;
        }

        public static int IsEnabledMessageCompanion() {
            int i = IsEnabledMessageCompanion;
            int i2 = i % 6901856;
            IsEnabledMessageCompanion = i + 1;
            if (i2 != 0) {
                return IsEnabledMessage;
            }
            int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
            IsEnabledMessage = i3;
            return i3;
        }

        public PartnerRequest create() {
            return this.partnerRequest;
        }
    }

    public void setState(PartnerRequestState partnerRequestState) {
        this.mState = partnerRequestState;
    }

    public PartnerRequestState getState() {
        return this.mState;
    }
}
