package com.tencent.could.huiyansdk.manager;

import android.os.Message;
import android.util.SparseArray;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.entity.TuringResultCacheEntity;
import com.tencent.could.huiyansdk.enums.AuthState;
import com.tencent.could.huiyansdk.enums.HuiYanAuthEvent;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.turing.f;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public com.tencent.could.huiyansdk.callback.a b;
    public com.tencent.could.huiyansdk.callback.b c;
    public f l;
    public SparseArray<HuiYanAuthTipsEvent> m;
    public HuiYanAuthTipsEvent n;

    /* JADX INFO: renamed from: o */
    public int f235o;
    public int p;
    public int q;
    public int r;
    public AuthState a = AuthState.PREPARE;
    public boolean d = false;
    public int i = -1;
    public int j = -1;
    public int k = 3;
    public volatile boolean s = false;
    public int[] e = {R.string.fl_no_face, R.string.fl_incomplete_face, R.string.fl_pose_incorrect, R.string.fl_no_left_face, R.string.fl_no_right_face, R.string.fl_no_chin, R.string.fl_no_mouth, R.string.fl_no_nose, R.string.fl_no_left_eye, R.string.fl_no_right_eye, R.string.fl_pose_closer, R.string.fl_pose_farer, R.string.fl_too_many_faces, R.string.fl_pose_open_eye, R.string.fl_close_mouth, R.string.fl_pose_open_eye, R.string.msg_fsm_pause};
    public int[] f = {R.string.fl_act_blink, R.string.fl_act_open_mouth, R.string.fl_act_shake_head, R.string.fl_act_nod_head, R.string.fl_pose_keep};
    public int[] g = {R.string.fl_act_screen_shaking};
    public int[] h = {R.string.rst_succeed, R.string.rst_failed, R.string.net_fetch_data, R.string.net_fetch_failed, R.string.net_reporting, R.string.msg_net_error, R.string.msg_param_error, R.string.msg_inner_error, R.string.msg_user_cancel, R.string.msg_cam_error, R.string.msg_light_dark, R.string.msg_light_norm, R.string.msg_light_bright};

    public class a implements com.tencent.could.huiyansdk.callback.d {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(boolean z, String str, String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }

        public void a() {
            e.a.a.a(2, "AuthStateManager", "start compare.");
            b.this.a(AuthState.AUTH_END, (Object) null);
            j.a.a.a(HuiYanAuthEvent.LOCAL_DETECTION_DONE, true);
            if (this.a) {
                j.a.a.a(this.b, this.c);
            } else {
                j.a.a.a(this.b, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.manager.b$b */
    public static final class C0259b {
        public static final b a = new b();
    }

    public b() {
        a();
    }

    public void a(final String str) {
        e.a.a.a(2, "AuthStateManager", "do live compare result");
        f fVar = this.l;
        if (fVar == null) {
            b(str, true, "");
        } else {
            fVar.c(new com.tencent.could.huiyansdk.callback.e() { // from class: com.tencent.could.huiyansdk.manager.b$$ExternalSyntheticLambda0
                @Override // com.tencent.could.huiyansdk.callback.e
                public final void a(boolean z, String str2) {
                    this.f$0.b(str, z, str2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void b(String str, boolean z, String str2) {
        com.tencent.could.huiyansdk.turing.f fVar = f.a.a;
        a aVar = new a(z, str, str2);
        TuringResultCacheEntity turingResultCacheEntity = fVar.f;
        if (turingResultCacheEntity == null || !turingResultCacheEntity.isNeedFrameCheck() || fVar.e) {
            aVar.a();
            return;
        }
        fVar.i = aVar;
        if (fVar.n != null) {
            Message messageObtainMessage = fVar.n.obtainMessage();
            messageObtainMessage.what = 4;
            fVar.n.sendMessageDelayed(messageObtainMessage, fVar.a);
            return;
        }
        e.a.a.a(2, "TuringSdkHelper", "waiting handler is null!");
    }

    public final void a() {
        if (this.m == null) {
            SparseArray<HuiYanAuthTipsEvent> sparseArray = new SparseArray<>(20);
            this.m = sparseArray;
            sparseArray.put(R.string.fl_act_open_mouth, HuiYanAuthTipsEvent.ACT_OPEN_MOUTH);
            this.m.put(R.string.fl_act_blink, HuiYanAuthTipsEvent.ACT_BLINK);
            this.m.put(R.string.fl_act_nod_head, HuiYanAuthTipsEvent.ACT_NOD_HEAD);
            this.m.put(R.string.fl_act_shake_head, HuiYanAuthTipsEvent.ACT_SHAKE_HEAD);
            this.m.put(R.string.fl_act_screen_shaking, HuiYanAuthTipsEvent.ACT_SCREEN_SHAKING);
            this.m.put(R.string.fl_no_face, HuiYanAuthTipsEvent.NO_FACE);
            this.m.put(R.string.fl_no_left_face, HuiYanAuthTipsEvent.NO_LEFT_FACE);
            this.m.put(R.string.fl_no_right_face, HuiYanAuthTipsEvent.NO_RIGHT_FACE);
            this.m.put(R.string.fl_no_chin, HuiYanAuthTipsEvent.NO_CHIN);
            this.m.put(R.string.fl_no_mouth, HuiYanAuthTipsEvent.NO_MOUTH);
            this.m.put(R.string.fl_no_nose, HuiYanAuthTipsEvent.NO_NOSE);
            this.m.put(R.string.fl_no_left_eye, HuiYanAuthTipsEvent.NO_LEFT_EYE);
            this.m.put(R.string.fl_no_right_eye, HuiYanAuthTipsEvent.NO_RIGHT_EYE);
            this.m.put(R.string.fl_pose_keep, HuiYanAuthTipsEvent.POSE_KEEP);
            this.m.put(R.string.fl_incomplete_face, HuiYanAuthTipsEvent.INCOMPLETE_FACE);
            this.m.put(R.string.fl_pose_closer, HuiYanAuthTipsEvent.POSE_CLOSER);
            this.m.put(R.string.fl_pose_farer, HuiYanAuthTipsEvent.POSE_FARTHER);
            this.m.put(R.string.fl_pose_incorrect, HuiYanAuthTipsEvent.POSE_INCORRECT);
            this.m.put(R.string.fl_too_many_faces, HuiYanAuthTipsEvent.TOO_MANY_FACE);
            this.m.put(R.string.fl_pose_open_eye, HuiYanAuthTipsEvent.POSE_OPEN_EYE);
        }
        this.n = HuiYanAuthTipsEvent.NONE;
    }

    public void a(AuthState authState, Object obj) {
        this.a = authState;
        com.tencent.could.huiyansdk.callback.a aVar = this.b;
        if (aVar != null) {
            aVar.a(authState, obj);
        }
    }

    public final void a(int i) {
        com.tencent.could.huiyansdk.callback.b bVar = this.c;
        if (bVar != null) {
            ((com.tencent.could.huiyansdk.fragments.f) bVar).b(i);
        }
    }

    public final boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }
}
