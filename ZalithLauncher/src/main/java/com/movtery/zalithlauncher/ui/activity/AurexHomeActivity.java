package com.movtery.zalithlauncher.ui.activity;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.movtery.zalithlauncher.feature.accounts.AccountType;
import com.movtery.zalithlauncher.feature.accounts.AccountsManager;
import com.movtery.zalithlauncher.feature.customprofilepath.ProfilePathHome;
import com.movtery.zalithlauncher.feature.version.Version;
import com.movtery.zalithlauncher.feature.version.VersionsManager;
import com.movtery.zalithlauncher.launch.LaunchGame;
import com.movtery.zalithlauncher.renderer.Renderers;
import com.movtery.zalithlauncher.setting.AllSettings;
import com.movtery.zalithlauncher.utils.path.PathManager;
import com.movtery.zalithlauncher.utils.skin.SkinLoader;

import net.kdt.pojavlaunch.tasks.AsyncVersionList;
import net.kdt.pojavlaunch.value.MinecraftAccount;

import org.greenrobot.eventbus.EventBus;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * AUREX Launcher home. Engine: Pojav/Zalith (GPLv3, credited in About). UI: AUREX.
 * Every button is wired to real engine data, or opens an honest "not wired yet"
 * screen. No fake profile, no browser intents, no Zalith UI.
 */
public class AurexHomeActivity extends BaseActivity {
    // {name, bg, panel, deep, accent, light, text}
    private static final String[][] PALETTES = {
        {"Crimson Night", "#2B010B", "#540012", "#8F001A", "#D4193C", "#FF6B7A", "#FFE7EA"},
        {"Frostbite", "#04121F", "#0B3B5C", "#0B3B5C", "#1283C4", "#5EC8F2", "#E6F6FF"},
        {"Ember Gold", "#1A0E00", "#5C3300", "#5C3300", "#C47A12", "#F2B45E", "#FFF3E0"},
        {"Royal Void", "#12041F", "#3B0B5C", "#3B0B5C", "#7A12C4", "#B45EF2", "#F3E6FF"},
        {"Steel Phantom", "#0B0F14", "#24303C", "#24303C", "#4A6478", "#8FB4C9", "#E8F1F6"},
        {"Jade Forest", "#02140C", "#0B4A2E", "#0B4A2E", "#12A35C", "#5EF2A8", "#E6FFF2"},
        {"Deep Abyss", "#01060F", "#06284A", "#06284A", "#0B5FA5", "#4FA8E8", "#E0F1FF"},
        {"Neon Sakura", "#1F0414", "#5C0B3B", "#5C0B3B", "#C4127A", "#F25EB4", "#FFE6F3"}
    };
    private static final int REQ_SKIN = 101;
    private static final int REQ_CAPE = 102;
    private static final int REQ_MOD = 103;

    private int palette = 0;
    private String currentScreen = "Home";

    private int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }
    private int bg() { return Color.parseColor(PALETTES[palette][1]); }
    private int panel() { return Color.parseColor(PALETTES[palette][2]); }
    private int deep() { return Color.parseColor(PALETTES[palette][3]); }
    private int accent() { return Color.parseColor(PALETTES[palette][4]); }
    private int light() { return Color.parseColor(PALETTES[palette][5]); }
    private int textCol() { return Color.parseColor(PALETTES[palette][6]); }

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);
        setTitle("AUREX Launcher");
        palette = getSharedPreferences("aurex", MODE_PRIVATE).getInt("palette", 0);
        if (palette < 0 || palette >= PALETTES.length) palette = 0;
        AccountsManager.INSTANCE.reload();
        VersionsManager.INSTANCE.refresh("AurexHome", false);
        new AsyncVersionList().getVersionList(versions ->
            EventBus.getDefault().postSticky(new com.movtery.zalithlauncher.event.sticky.MinecraftVersionValueEvent(versions)), false);
        showSplash();
    }

    // ---------- small UI helpers ----------
    private GradientDrawable cardBg(int fill, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill); d.setCornerRadius(28); d.setStroke(2, stroke);
        return d;
    }
    private TextView text(String s, float sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        return t;
    }
    private Button btn(String s, boolean primary, View.OnClickListener l) {
        Button b = new Button(this);
        b.setText(s); b.setAllCaps(false); b.setTextColor(primary ? Color.WHITE : textCol());
        b.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
        b.setBackground(cardBg(primary ? accent() : deep(), accent()));
        b.setPadding(36, 18, 36, 18);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -2);
        lp.setMargins(8, 8, 8, 8); b.setLayoutParams(lp);
        b.setOnClickListener(l);
        return b;
    }
    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL); l.setPadding(48, 32, 48, 32);
        return l;
    }
    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL); l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }
    private void setScreen(LinearLayout body) {
        ScrollView sv = new ScrollView(this);
        sv.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{bg(), panel(), bg()}));
        sv.addView(body);
        sv.setFillViewport(true);
        setContentView(sv);
    }
    private LinearLayout card() {
        LinearLayout c = column();
        c.setBackground(cardBg(Color.argb(190, Color.red(panel()), Color.green(panel()), Color.blue(panel())), accent()));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 10, 0, 10); c.setLayoutParams(lp);
        return c;
    }
    private ImageView logoView(int size) {
        ImageView iv = new ImageView(this);
        iv.setImageResource(com.movtery.zalithlauncher.R.mipmap.ic_launcher);
        iv.setLayoutParams(new LinearLayout.LayoutParams(size, size));
        return iv;
    }
    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_LONG).show(); }
    private void confirm(String title, String msg, Runnable onYes) {
        new AlertDialog.Builder(this).setTitle(title).setMessage(msg)
            .setPositiveButton("Yes", (d, w) -> onYes.run())
            .setNegativeButton("Cancel", null).show();
    }
    private TextView spacer() {
        TextView s = text("", 14, textCol(), false);
        s.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
        return s;
    }

    // ---------- account state (real data only) ----------
    /** Null when no account exists at all. The engine getter auto-selects the
     *  first saved account, so "guest" means: zero accounts saved. */
    private MinecraftAccount currentAccountOrNull() {
        AccountsManager.INSTANCE.reload();
        if (AccountsManager.INSTANCE.getAllAccounts().isEmpty()) return null;
        return AccountsManager.INSTANCE.getCurrentAccount();
    }
    private String accountTypeLabel(MinecraftAccount a) {
        return a.accountType != null && !a.accountType.isEmpty() ? a.accountType : "Local";
    }
    private ImageView avatarView(MinecraftAccount a, int size) {
        ImageView iv = new ImageView(this);
        iv.setLayoutParams(new LinearLayout.LayoutParams(size, size));
        try {
            iv.setImageDrawable(SkinLoader.getAvatarDrawable(this, a, Math.max(size, 96)));
        } catch (Exception ignored) {
            iv.setImageResource(com.movtery.zalithlauncher.R.mipmap.ic_launcher);
        }
        return iv;
    }

    // ---------- splash / welcome ----------
    private void showSplash() {
        LinearLayout l = column(); l.setGravity(Gravity.CENTER);
        l.addView(logoView(220));
        TextView a = text("AUREX LAUNCHER", 48, light(), true); a.setGravity(Gravity.CENTER);
        TextView b = text("Made by KaizerSR", 17, textCol(), false); b.setGravity(Gravity.CENTER);
        l.addView(a); l.addView(b);
        setScreen(l);
        l.postDelayed(() -> { if (!isFinishing()) showWelcome(); }, 2200);
    }
    private void showWelcome() {
        LinearLayout l = column(); l.setGravity(Gravity.CENTER);
        l.addView(logoView(180));
        TextView a = text("Welcome to AUREX", 36, textCol(), true); a.setGravity(Gravity.CENTER);
        TextView b = text("Your Minecraft Java launcher. Pick an instance, press PLAY, and jump straight into the game.", 17, textCol(), false);
        b.setGravity(Gravity.CENTER);
        Button go = btn("GET STARTED", true, v -> showHome()); go.setTextSize(20);
        l.addView(a); l.addView(b); l.addView(go);
        setScreen(l);
    }

    // ---------- shell: HTML side rail + header, native Views ----------
    private Button railBtn(String label, boolean active, View.OnClickListener l) {
        Button b = btn(label, active, l);
        b.setTextSize(13);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(58));
        lp.setMargins(dp(8), dp(4), dp(8), dp(4)); b.setLayoutParams(lp);
        return b;
    }
    private LinearLayout shell(String title) {
        currentScreen = title;
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{bg(), panel(), bg()}));

        LinearLayout rail = new LinearLayout(this);
        rail.setOrientation(LinearLayout.VERTICAL);
        rail.setGravity(Gravity.CENTER_HORIZONTAL);
        rail.setPadding(dp(6), dp(14), dp(6), dp(12));
        rail.setBackground(cardBg(Color.argb(210, Color.red(bg()), Color.green(bg()), Color.blue(bg())), accent()));
        rail.setLayoutParams(new LinearLayout.LayoutParams(dp(104), -1));
        rail.addView(logoView(dp(58)));
        TextView railName = text("AUREX", 15, light(), true); railName.setGravity(Gravity.CENTER);
        rail.addView(railName);
        String[][] nav = {{"⌂\nHome","Home"},{"▦\nMods","Mods"},{"⚡\nPerformance","Performance"},
            {"⚙\nSettings","Settings"},{"▣\nInstances","Instances"},{"◉\nAccounts","Accounts"},
            {"✦\nWardrobe","Wardrobe"},{"ⓘ\nAbout","About"}};
        for (String[] n : nav) rail.addView(railBtn(n[0], title.equals(n[1]), v -> showScreen(n[1])));
        rail.addView(spacer());
        rail.addView(railBtn("◐\nPalette", false, v -> showPaletteDialog()));
        root.addView(rail);

        LinearLayout main = column();
        main.setPadding(dp(24), dp(14), dp(24), dp(20));
        main.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1));
        LinearLayout top = row();
        LinearLayout brand = new LinearLayout(this); brand.setOrientation(LinearLayout.VERTICAL);
        brand.addView(text("AUREX", 30, textCol(), true));
        brand.addView(text("LAUNCHER · BY KAIZERSR", 10, light(), true));
        top.addView(brand); top.addView(spacer());
        MinecraftAccount acc = currentAccountOrNull();
        if (acc != null) {
            LinearLayout pill = row();
            pill.setBackground(cardBg(deep(), accent())); pill.setPadding(dp(6), dp(5), dp(14), dp(5));
            pill.addView(avatarView(acc, dp(42)));
            LinearLayout names = new LinearLayout(this); names.setOrientation(LinearLayout.VERTICAL);
            names.setPadding(dp(10), 0, 0, 0);
            names.addView(text(acc.username, 15, textCol(), true));
            names.addView(text("● " + accountTypeLabel(acc) + " account  ›", 11, light(), false));
            pill.addView(names); pill.setOnClickListener(v -> showAccounts());
            top.addView(pill);
        } else {
            top.addView(btn("Login", true, v -> showAccounts()));
        }
        top.addView(btn("◐", false, v -> showPaletteDialog()));
        top.addView(btn("⏻  QUIT", false, v -> finishAffinity()));
        main.addView(top);

        ScrollView sv = new ScrollView(this); sv.setFillViewport(true);
        LinearLayout content = column(); content.setPadding(0, dp(10), 0, dp(24));
        sv.addView(content); main.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1));
        root.addView(main);
        setContentView(root);
        return content;
    }
    private void showScreen(String name) {
        switch (name) {
            case "Instances": showInstances(); break;
            case "Accounts": showAccounts(); break;
            case "Wardrobe": showWardrobe(); break;
            case "Mods": showMods(); break;
            case "Performance": showPerformance(); break;
            case "Settings": showSettings(); break;
            case "About": showAbout(); break;
            default: showHome(); break;
        }
    }
    /** Honest screen for features the engine has but AUREX UI has not wired yet. */
    private void showHonest(String title, String body, String backTo) {
        LinearLayout c = shell(title);
        currentScreen = backTo; // palette re-render returns to the parent screen
        LinearLayout card = card();
        card.addView(text(body, 16, textCol(), false));
        c.addView(card);
        c.addView(btn("Back", true, v -> showScreen(backTo)));
    }

    // ---------- Home (HTML hero + saved instances + performance + tools) ----------
    private void showHome() {
        LinearLayout c = shell("Home");
        MinecraftAccount acc = currentAccountOrNull();
        Version v = VersionsManager.INSTANCE.getCurrentVersion();
        c.addView(text(acc != null ? "Hello, " + acc.username : "Hello, Guest", 30, textCol(), true));
        c.addView(text(acc != null ? "Your pack is set — renderer, RAM and mods are ready. Just hit PLAY."
            : "Login first. Your profile will appear here only after login.", 15, light(), false));

        LinearLayout hero = card();
        LinearLayout heroTop = row();
        heroTop.addView(text("SELECTED INSTANCE", 11, light(), true)); heroTop.addView(spacer());
        heroTop.addView(btn("Edit instance", false, view -> showInstances()));
        hero.addView(heroTop);
        hero.addView(text(v != null ? v.getVersionName() : "No instance yet", 32, textCol(), true));
        int ram = 2048; try { ram = AllSettings.getRamAllocation().getValue().getValue(); } catch (Exception ignored) {}
        File[] jars = v == null ? new File[0] : modsDir(v).listFiles((d,n)->n.toLowerCase(Locale.ROOT).endsWith(".jar"));
        int modCount = jars == null ? 0 : jars.length;
        hero.addView(text("Java 1.21.11   •   Fabric   •   " + modCount + " mods   •   "
            + AllSettings.getRenderer().getValue() + "   •   " + ram + " MB RAM", 14, light(), true));
        Button play = btn("▶   PLAY", true, view -> play());
        play.setTextSize(24); play.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(72)));
        hero.addView(play);
        hero.addView(text("Launches directly into the game. First launch downloads game files.", 13, light(), false));
        c.addView(hero);

        LinearLayout sec = row(); sec.addView(text("Saved instances", 20, textCol(), true)); sec.addView(spacer());
        sec.addView(btn("+ Create new instance", false, view -> showInstances())); c.addView(sec);
        List<Version> versions = VersionsManager.INSTANCE.getVersions();
        if (versions.isEmpty()) c.addView(text("No saved instance yet.", 15, light(), false));
        for (Version ver : versions) {
            LinearLayout card = card(); LinearLayout r = row();
            boolean sel = v != null && ver.getVersionName().equals(v.getVersionName());
            r.addView(text((sel ? "●  " : "○  ") + ver.getVersionName(), 18, textCol(), true)); r.addView(spacer());
            r.addView(btn(sel ? "Selected" : "Select", sel, view -> {
                VersionsManager.INSTANCE.saveCurrentVersion(ver.getVersionName()); showHome();
            }));
            card.addView(r); c.addView(card);
        }

        LinearLayout perf = card();
        perf.addView(text("Performance", 20, textCol(), true));
        perf.addView(text(Build.MANUFACTURER + " " + Build.MODEL + "  •  " + Runtime.getRuntime().availableProcessors()
            + " CPU cores  •  " + ram + " MB allocated  •  " + modCount + " mods loaded", 15, light(), false));
        perf.addView(btn("OPEN PERFORMANCE  ›", true, view -> showPerformance()));
        c.addView(perf);

        c.addView(text("Tools", 20, textCol(), true));
        LinearLayout tools = row();
        tools.addView(btn("Instances", false, view -> showInstances()));
        tools.addView(btn("Wardrobe", false, view -> showWardrobe()));
        tools.addView(btn("Mods", false, view -> showMods()));
        tools.addView(btn("Settings", false, view -> showSettings()));
        tools.addView(btn("About", false, view -> showAbout()));
        HorizontalScrollView hsv = new HorizontalScrollView(this); hsv.addView(tools); c.addView(hsv);
    }

    private void play() {
        MinecraftAccount acc = currentAccountOrNull();
        if (acc == null) {
            toast("Login first - add an account to play");
            showAccounts();
            return;
        }
        AccountsManager.INSTANCE.setCurrentAccount(acc);
        Version v = VersionsManager.INSTANCE.getCurrentVersion();
        if (v == null) {
            toast("Create a 1.21.11 instance first");
            showInstances();
            return;
        }
        LaunchGame.preLaunch(this, v);
    }

    // ---------- Instances ----------
    private void showInstances() {
        LinearLayout c = shell("Instances");
        VersionsManager.INSTANCE.refresh("AurexInstances", false);
        Version current = VersionsManager.INSTANCE.getCurrentVersion();
        List<Version> versions = VersionsManager.INSTANCE.getVersions();
        if (versions.isEmpty()) c.addView(text("No instance yet. Create one below.", 17, textCol(), false));
        for (Version v : versions) {
            boolean isCurrent = current != null && v.getVersionName().equals(current.getVersionName());
            LinearLayout card = card();
            LinearLayout r = row();
            r.addView(text(v.getVersionName() + (isCurrent ? "  (selected)" : ""), 19, textCol(), true));
            r.addView(spacer());
            r.addView(btn(isCurrent ? "Selected" : "Select", isCurrent, view -> {
                VersionsManager.INSTANCE.saveCurrentVersion(v.getVersionName());
                toast("Selected: " + v.getVersionName());
                showInstances();
            }));
            r.addView(btn("Delete", false, view -> confirm("Delete instance?",
                v.getVersionName() + " and its files will be deleted.", () -> {
                    deleteRec(v.getVersionPath());
                    VersionsManager.INSTANCE.refresh("AurexDelete", false);
                    showInstances();
                })));
            card.addView(r);
            c.addView(card);
        }
        LinearLayout actions = row();
        actions.addView(btn("Create 1.21.11 instance", true, view -> createInstance("1.21.11")));
        actions.addView(btn("Create custom name...", false, view -> showCreateCustomDialog()));
        c.addView(actions);
        c.addView(text("A custom name creates its own instance folder. On first PLAY the engine downloads the game files for that version name, so use a real Minecraft version name (example: 1.21.11).", 14, textCol(), false));
    }
    private void showCreateCustomDialog() {
        EditText input = new EditText(this);
        input.setHint("Instance name, example: 1.21.11");
        new AlertDialog.Builder(this).setTitle("Custom instance").setView(input)
            .setPositiveButton("Create", (d, w) -> {
                String name = input.getText().toString().trim();
                if (!name.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,31}") || name.contains("..")) {
                    toast("Use letters, numbers, dot, dash or underscore (max 32)");
                    return;
                }
                createInstance(name);
            })
            .setNegativeButton("Cancel", null).show();
    }
    private void createInstance(String name) {
        try {
            File dir = new File(ProfilePathHome.getVersionsHome(), name);
            dir.mkdirs();
            File json = new File(dir, name + ".json");
            if (!json.exists()) {
                try (FileWriter w = new FileWriter(json)) { w.write("{\"id\":\"" + name + "\"}"); }
            }
            VersionsManager.INSTANCE.refresh("AurexCreate", false);
            VersionsManager.INSTANCE.saveCurrentVersion(name);
            toast("Instance ready: " + name + " - press PLAY to download and launch");
            showHome();
        } catch (Exception e) {
            toast("Create failed: " + e.getMessage());
        }
    }
    private void deleteRec(File f) {
        if (f == null || !f.exists()) return;
        File[] kids = f.listFiles();
        if (kids != null) for (File k : kids) deleteRec(k);
        f.delete();
    }

    // ---------- Accounts ----------
    private void showAccounts() {
        LinearLayout c = shell("Accounts");
        AccountsManager.INSTANCE.reload();
        List<MinecraftAccount> accounts = AccountsManager.INSTANCE.getAllAccounts();
        MinecraftAccount current = accounts.isEmpty() ? null : AccountsManager.INSTANCE.getCurrentAccount();
        if (accounts.isEmpty()) {
            LinearLayout card = card();
            card.addView(text("No account yet - you are a Guest.", 17, textCol(), true));
            card.addView(text("Add a local account below to play offline. It takes 5 seconds.", 15, textCol(), false));
            c.addView(card);
        }
        for (MinecraftAccount a : accounts) {
            boolean isCurrent = current != null && a.getUniqueUUID().equals(current.getUniqueUUID());
            LinearLayout card = card();
            LinearLayout r = row();
            r.addView(avatarView(a, 72));
            LinearLayout names = new LinearLayout(this);
            names.setOrientation(LinearLayout.VERTICAL);
            names.setPadding(20, 0, 0, 0);
            names.addView(text(a.username + (isCurrent ? "  (in use)" : ""), 19, textCol(), true));
            names.addView(text(accountTypeLabel(a) + " account", 14, light(), false));
            r.addView(names);
            r.addView(spacer());
            r.addView(btn(isCurrent ? "In use" : "Use", isCurrent, view -> {
                AccountsManager.INSTANCE.setCurrentAccount(a);
                toast("Using account: " + a.username);
                showHome();
            }));
            r.addView(btn("Delete", false, view -> confirm("Delete account?",
                a.username + " (" + accountTypeLabel(a) + ") will be removed from this device.", () -> {
                    // Engine has no delete-account API: account = one file in DIR_ACCOUNT_NEW.
                    new File(PathManager.DIR_ACCOUNT_NEW, a.getUniqueUUID()).delete();
                    skinFile(a).delete();
                    capeFile(a).delete();
                    AccountsManager.INSTANCE.reload();
                    toast("Deleted: " + a.username);
                    showAccounts();
                })));
            card.addView(r);
            c.addView(card);
        }
        LinearLayout actions = row();
        actions.addView(btn("Add local account", true, view -> showAddLocalDialog()));
        actions.addView(btn("Microsoft sign-in", false, view -> showHonest("Microsoft sign-in",
            "Microsoft sign-in is not wired into the AUREX UI yet in this beta.\n\n"
            + "The engine underneath supports Microsoft and Local account types, but the AUREX screens for the Microsoft login flow are not connected yet, so this button cannot sign you in today.\n\n"
            + "For now, add a local account to play offline. Microsoft sign-in will come in a later beta.", "Accounts")));
        actions.addView(btn("Ely.by sign-in", false, view -> showHonest("Ely.by sign-in",
            "Ely.by sign-in is not available in this beta.\n\n"
            + "The engine's account types are only Microsoft and Local - there is no Ely.by account type in the engine, so AUREX cannot sign in with Ely.by yet.\n\n"
            + "For now, add a local account to play offline.", "Accounts")));
        c.addView(actions);
        c.addView(text("Local accounts work offline. Your skin from the Wardrobe is applied to your local account.", 14, textCol(), false));
    }
    private void showAddLocalDialog() {
        EditText input = new EditText(this);
        input.setHint("Username (3-16 letters, numbers or _)");
        new AlertDialog.Builder(this).setTitle("Local account").setView(input)
            .setPositiveButton("Create", (d, w) -> {
                String name = input.getText().toString().trim();
                if (!name.matches("[A-Za-z0-9_]{3,16}")) {
                    toast("Username must be 3-16 letters, numbers or _");
                    return;
                }
                for (MinecraftAccount a : AccountsManager.INSTANCE.getAllAccounts()) {
                    if (a.username != null && a.username.equalsIgnoreCase(name)) {
                        toast("That username already exists - tap Use on it");
                        return;
                    }
                }
                MinecraftAccount a = new MinecraftAccount();
                a.username = name;
                a.accountType = AccountType.LOCAL.getType();
                try {
                    a.save();
                } catch (Exception e) {
                    toast("Could not save account: " + e.getMessage());
                    return;
                }
                AccountsManager.INSTANCE.reload();
                AccountsManager.INSTANCE.setCurrentAccount(a);
                toast("Welcome, " + name);
                showHome();
            })
            .setNegativeButton("Cancel", null).show();
    }

    // ---------- Wardrobe ----------
    private File skinFile(MinecraftAccount a) {
        return new File(PathManager.DIR_USER_SKIN, a.getUniqueUUID() + ".png");
    }
    private File capeFile(MinecraftAccount a) {
        return new File(PathManager.DIR_USER_SKIN, "cape-" + a.getUniqueUUID() + ".png");
    }
    private void showWardrobe() {
        LinearLayout c = shell("Wardrobe");
        MinecraftAccount acc = currentAccountOrNull();
        if (acc == null) {
            LinearLayout card = card();
            card.addView(text("Login first to use the Wardrobe.", 18, textCol(), true));
            card.addView(text("Your skin is saved per account, so AUREX needs to know which account it belongs to.", 15, textCol(), false));
            card.addView(btn("Go to Accounts", true, v -> showAccounts()));
            c.addView(card);
            return;
        }
        LinearLayout skin = card();
        skin.addView(text("SKIN - " + acc.username, 13, light(), true));
        LinearLayout preview = row();
        preview.addView(avatarView(acc, 110));
        File sf = skinFile(acc);
        Bitmap bmp = sf.exists() ? BitmapFactory.decodeFile(sf.getAbsolutePath()) : null;
        if (bmp != null) {
            ImageView full = new ImageView(this);
            full.setImageBitmap(bmp);
            full.setScaleType(ImageView.ScaleType.FIT_XY);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(220, bmp.getHeight() >= 64 ? 220 : 110);
            lp.setMargins(28, 0, 0, 0);
            full.setLayoutParams(lp);
            preview.addView(full);
            skin.addView(preview);
            skin.addView(text("Custom skin saved (" + bmp.getWidth() + "x" + bmp.getHeight() + "). It is used for this account in game.", 15, textCol(), false));
        } else {
            skin.addView(preview);
            skin.addView(text("No custom skin yet - the default skin is shown. Upload a 64x64 (or old 64x32) skin PNG.", 15, textCol(), false));
        }
        LinearLayout skinActions = row();
        skinActions.addView(btn("Upload skin PNG", true, v -> pickFile(REQ_SKIN, "image/png")));
        if (sf.exists()) skinActions.addView(btn("Remove skin", false, v -> confirm("Remove skin?",
            "Your custom skin for " + acc.username + " will be deleted.", () -> {
                skinFile(acc).delete();
                toast("Skin removed");
                showWardrobe();
            })));
        skin.addView(skinActions);
        c.addView(skin);

        LinearLayout cape = card();
        cape.addView(text("CAPE", 13, light(), true));
        File cf = capeFile(acc);
        Bitmap capeBmp = cf.exists() ? BitmapFactory.decodeFile(cf.getAbsolutePath()) : null;
        if (capeBmp != null) {
            ImageView iv = new ImageView(this);
            iv.setImageBitmap(capeBmp);
            iv.setScaleType(ImageView.ScaleType.FIT_XY);
            iv.setLayoutParams(new LinearLayout.LayoutParams(220, 110));
            cape.addView(iv);
            cape.addView(text("Cape file saved on this device only. It is NOT applied in game - the engine has no cape support for local accounts yet.", 15, textCol(), false));
        } else {
            cape.addView(text("No cape file saved. The engine has no cape support for local accounts yet, so an uploaded cape is only saved on this device - it will not show in game.", 15, textCol(), false));
        }
        LinearLayout capeActions = row();
        capeActions.addView(btn("Upload cape PNG (saved only)", false, v -> pickFile(REQ_CAPE, "image/png")));
        if (cf.exists()) capeActions.addView(btn("Remove cape file", false, v -> {
            capeFile(acc).delete();
            toast("Cape file removed");
            showWardrobe();
        }));
        cape.addView(capeActions);
        c.addView(cape);
    }

    // ---------- Mods ----------
    private File modsDir(Version v) { return new File(v.getGameDir(), "mods"); }
    private void showMods() {
        LinearLayout c = shell("Mods");
        Version v = VersionsManager.INSTANCE.getCurrentVersion();
        if (v == null) {
            LinearLayout card = card();
            card.addView(text("No instance selected.", 18, textCol(), true));
            card.addView(text("Mods live inside an instance. Create or select one first.", 15, textCol(), false));
            card.addView(btn("Go to Instances", true, view -> showInstances()));
            c.addView(card);
            return;
        }
        File dir = modsDir(v);
        File[] jars = dir.exists() ? dir.listFiles((d, name) -> name.toLowerCase(Locale.ROOT).endsWith(".jar")) : null;
        if (jars == null) jars = new File[0];
        Arrays.sort(jars, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        c.addView(text(jars.length + (jars.length == 1 ? " mod" : " mods") + " in " + v.getVersionName(), 19, textCol(), true));
        c.addView(text(dir.getAbsolutePath(), 13, light(), false));
        if (jars.length == 0) c.addView(text("No .jar mods yet. Add one below.", 16, textCol(), false));
        for (File jar : jars) {
            LinearLayout card = card();
            LinearLayout r = row();
            LinearLayout names = new LinearLayout(this);
            names.setOrientation(LinearLayout.VERTICAL);
            names.addView(text(jar.getName(), 17, textCol(), true));
            names.addView(text(Math.max(1, jar.length() / 1024) + " KB", 13, light(), false));
            r.addView(names);
            r.addView(spacer());
            r.addView(btn("Delete", false, view -> confirm("Delete mod?",
                jar.getName() + " will be deleted from " + v.getVersionName() + ".", () -> {
                    if (jar.delete()) toast("Deleted: " + jar.getName());
                    else toast("Could not delete " + jar.getName());
                    showMods();
                })));
            card.addView(r);
            c.addView(card);
        }
        LinearLayout actions = row();
        actions.addView(btn("Add mod (.jar)", true, view -> pickFile(REQ_MOD, "*/*")));
        actions.addView(btn("Mod library / Modrinth", false, view -> showHonest("Mod library",
            "The mod library is not wired into the AUREX UI yet in this beta.\n\n"
            + "The engine underneath has Modrinth download helpers, but the AUREX library screens (search, download, install) are not connected yet.\n\n"
            + "For now, use Add mod (.jar) to install a mod file you already have. The library will come in a later beta.", "Mods")));
        c.addView(actions);
    }

    // ---------- file picker ----------
    private void pickFile(int request, String type) {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType(type);
        try {
            startActivityForResult(i, request);
        } catch (Exception e) {
            toast("No file picker available on this device");
        }
    }
    private byte[] readAll(Uri uri) throws Exception {
        try (InputStream in = getContentResolver().openInputStream(uri);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            if (in == null) throw new Exception("Could not open file");
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return out.toByteArray();
        }
    }
    private void writeBytes(File dest, byte[] data) throws Exception {
        if (dest.getParentFile() != null) dest.getParentFile().mkdirs();
        try (FileOutputStream out = new FileOutputStream(dest)) { out.write(data); }
    }
    private String displayName(Uri uri) {
        try (Cursor cur = getContentResolver().query(uri, null, null, null, null)) {
            if (cur != null && cur.moveToFirst()) {
                int idx = cur.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (idx >= 0) return cur.getString(idx);
            }
        } catch (Exception ignored) {}
        return null;
    }
    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) return;
        Uri uri = data.getData();
        try {
            if (requestCode == REQ_SKIN || requestCode == REQ_CAPE) {
                MinecraftAccount acc = currentAccountOrNull();
                if (acc == null) { toast("Login first"); showAccounts(); return; }
                byte[] bytes = readAll(uri);
                Bitmap bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                if (bmp == null) { toast("That file is not a valid PNG image"); return; }
                if (requestCode == REQ_SKIN) {
                    boolean ok = bmp.getWidth() == 64 && (bmp.getHeight() == 64 || bmp.getHeight() == 32);
                    if (!ok) {
                        toast("Skin must be 64x64 or 64x32 - yours is " + bmp.getWidth() + "x" + bmp.getHeight());
                        return;
                    }
                    writeBytes(skinFile(acc), bytes);
                    toast("Skin saved for " + acc.username);
                } else {
                    writeBytes(capeFile(acc), bytes);
                    toast("Cape file saved (not applied in game yet)");
                }
                showWardrobe();
            } else if (requestCode == REQ_MOD) {
                Version v = VersionsManager.INSTANCE.getCurrentVersion();
                if (v == null) { toast("Select an instance first"); showInstances(); return; }
                String name = displayName(uri);
                if (name == null || !name.toLowerCase(Locale.ROOT).endsWith(".jar")) {
                    toast("Pick a .jar mod file");
                    return;
                }
                File dest = new File(modsDir(v), new File(name).getName());
                writeBytes(dest, readAll(uri));
                toast("Mod added: " + dest.getName());
                showMods();
            }
        } catch (Exception e) {
            toast("Failed: " + e.getMessage());
        }
    }

    // ---------- Performance (real device + engine settings) ----------
    private void showPerformance() {
        LinearLayout c = shell("Performance");
        ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        if (am != null) am.getMemoryInfo(mi);
        long totalGb = Math.max(1, Math.round(mi.totalMem / 1073741824.0));
        float refresh = 60f;
        try { refresh = getWindowManager().getDefaultDisplay().getRefreshRate(); } catch (Exception ignored) {}
        int ram = 2048; try { ram = AllSettings.getRamAllocation().getValue().getValue(); } catch (Exception ignored) {}
        LinearLayout card = card();
        card.addView(text("YOUR MOBILE", 11, light(), true));
        card.addView(text(Build.MANUFACTURER + " " + Build.MODEL, 26, textCol(), true));
        card.addView(text("CPU cores: " + Runtime.getRuntime().availableProcessors()
            + "\nDevice RAM: " + totalGb + " GB\nDisplay: " + Math.round(refresh) + " Hz"
            + "\nRenderer: " + AllSettings.getRenderer().getValue()
            + "\nAllocated RAM: " + ram + " MB", 16, light(), false));
        c.addView(card);
        LinearLayout actions = row();
        actions.addView(btn("DEFAULT", false, v -> {
            AllSettings.getRenderer().put("opengles2").save();
            try { AllSettings.getRamAllocation().getValue().put(2048).save(); } catch (Exception ignored) {}
            toast("AUREX default applied"); showPerformance();
        }));
        actions.addView(btn("OPTIMIZE", true, v -> {
            AllSettings.getRenderer().put("opengles2").save();
            try { Renderers.INSTANCE.setCurrentRenderer(this, "opengles2", true); } catch (Exception ignored) {}
            try { AllSettings.getRamAllocation().getValue().put(4096).save(); } catch (Exception ignored) {}
            toast("Optimized: Holy GL4ES + 4096 MB"); showPerformance();
        }));
        c.addView(actions);
        c.addView(text("FPS depends on world, render distance, mods and heat. AUREX does not fake an FPS number here.", 14, light(), false));
        c.addView(btn("Renderer, RAM and Java settings", false, v -> showSettings()));
    }

    // ---------- Settings ----------
    private void showSettings() {
        LinearLayout c = shell("Settings");
        LinearLayout renderer = card();
        renderer.addView(text("Renderer", 19, textCol(), true));
        LinearLayout r = row();
        String[][] renderers = {{"Holy GL4ES", "opengles2"}, {"Zink", "vulkan_zink"}, {"Freedreno", "freedreno"}};
        for (String[] ren : renderers) {
            r.addView(btn(ren[0], ren[1].equals(AllSettings.getRenderer().getValue()), view -> {
                AllSettings.getRenderer().put(ren[1]).save();
                try { Renderers.INSTANCE.setCurrentRenderer(this, ren[1], true); } catch (Exception ignored) {}
                showSettings();
            }));
        }
        renderer.addView(r);
        c.addView(renderer);

        LinearLayout ramCard = card();
        int ram = 2048;
        try { ram = AllSettings.getRamAllocation().getValue().getValue(); } catch (Exception ignored) {}
        TextView ramLabel = text("RAM: " + ram + " MB", 18, textCol(), true);
        ramCard.addView(ramLabel);
        SeekBar seek = new SeekBar(this);
        seek.setMax(8192); seek.setProgress(ram);
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                int val = Math.max(1024, p);
                ramLabel.setText("RAM: " + val + " MB");
                try { AllSettings.getRamAllocation().getValue().put(val).save(); } catch (Exception ignored) {}
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        ramCard.addView(seek);
        c.addView(ramCard);

        LinearLayout argsCard = card();
        argsCard.addView(text("Java arguments", 19, textCol(), true));
        EditText args = new EditText(this);
        args.setText(AllSettings.getJavaArgs().getValue());
        args.setTextColor(textCol());
        argsCard.addView(args);
        argsCard.addView(btn("Save Java arguments", true, view -> {
            AllSettings.getJavaArgs().put(args.getText().toString()).save();
            toast("Saved");
        }));
        c.addView(argsCard);

        LinearLayout palCard = card();
        palCard.addView(text("Colour palette: " + PALETTES[palette][0], 19, textCol(), true));
        for (int i = 0; i < PALETTES.length; i++) {
            final int idx = i;
            palCard.addView(btn(PALETTES[i][0], idx == palette, view -> {
                setPalette(idx);
                showSettings();
            }));
        }
        c.addView(palCard);
    }
    private void setPalette(int idx) {
        palette = idx;
        getSharedPreferences("aurex", MODE_PRIVATE).edit().putInt("palette", idx).apply();
    }
    private void showPaletteDialog() {
        String[] names = new String[PALETTES.length];
        for (int i = 0; i < PALETTES.length; i++) names[i] = PALETTES[i][0];
        new AlertDialog.Builder(this).setTitle("Colour palette")
            .setSingleChoiceItems(names, palette, (d, which) -> {
                setPalette(which);
                d.dismiss();
                showScreen(currentScreen);
            }).setNegativeButton("Cancel", null).show();
    }

    // ---------- About ----------
    private void showAbout() {
        LinearLayout c = shell("About");
        LinearLayout card = card();
        card.addView(text("AUREX Launcher Beta v0.1\nMade by KaizerSR\n\n"
            + "Engine credit: PojavLauncher and ZalithLauncher (GPLv3). Source stays open under GPLv3. UI and branding: AUREX.\n\n"
            + "Not affiliated with Mojang or Microsoft. Minecraft is a trademark of Mojang Synergies AB.\n\n"
            + "Target 1.21.11 Fabric. Version 26 not supported on this engine yet.\n\n"
            + "Not wired yet in this beta: Microsoft sign-in, Ely.by sign-in (no Ely.by account type in the engine), "
            + "cape applying in game (cape files are saved only), and the Modrinth mod library. "
            + "Everything else on these screens works with real data.", 16, textCol(), false));
        c.addView(card);
    }
}
