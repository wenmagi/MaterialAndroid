package code.system;

import android.app.Activity;
import android.content.Context;

public class Sell {

    public static final Boolean SELL = true;

    private Activity activity;

    public Sell(Activity activity) {
        this.activity = activity;
    }

    public void initAds() {

    }

    public static void initFirebase(Context context) {


    }

    public void requestRemoteConfig() {

    }

    /* show ads */
    public boolean showInterstitial() {
        return true;
    }

    public static void obtainFirebaseToken(Context context) {

    }

    public static void subscribeTopicNotif() {

    }

    public static boolean isSynced() {
        return false;
    }
}
