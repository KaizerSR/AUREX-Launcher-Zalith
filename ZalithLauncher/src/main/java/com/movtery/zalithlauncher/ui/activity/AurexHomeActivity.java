package com.movtery.zalithlauncher.ui.activity;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;
import android.view.ViewGroup;

import com.movtery.zalithlauncher.feature.accounts.AccountType;
import com.movtery.zalithlauncher.feature.accounts.AccountsManager;
import com.movtery.zalithlauncher.feature.customprofilepath.ProfilePathHome;
import com.movtery.zalithlauncher.feature.version.Version;
import com.movtery.zalithlauncher.feature.version.VersionsManager;
import com.movtery.zalithlauncher.launch.LaunchGame;
import com.movtery.zalithlauncher.renderer.Renderers;
import com.movtery.zalithlauncher.setting.AllSettings;

import net.kdt.pojavlaunch.tasks.AsyncVersionList;
import net.kdt.pojavlaunch.value.MinecraftAccount;

import org.greenrobot.eventbus.EventBus;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

/** AUREX Launcher home. Engine: Pojav/Zalith (GPLv3, credited in About). UI: AUREX. */
public class AurexHomeActivity extends BaseActivity {
    private static final String[][] PALETTES = {
        {"Crimson Night", "#2B010B", "#8F001A", "#D4193C", "#FF6B7A", "#FFE7EA"},
        {"Frostbite", "#04121F", "#0B3B5C", "#1283C4", "#5EC8F2", "#E6F6FF"},
        {"Ember Gold", "#1A0E00", "#5C3300", "#C47A12", "#F2B45E", "#FFF3E0"},
        {"Royal Void", "#12041F", "#3B0B5C", "#7A12C4", "#B45EF2", "#F3E6FF"},
        {"Steel Phantom", "#0B0F14", "#24303C", "#4A6478", "#8FB4C9", "#E8F1F6"},
        {"Jade Forest", "#02140C", "#0B4A2E", "#12A35C", "#5EF2A8", "#E6FFF2"},
        {"Deep Abyss", "#01060F", "#06284A", "#0B5FA5", "#4FA8E8", "#E0F1FF"},
        {"Neon Sakura", "#1F0414", "#5C0B3B", "#C4127A", "#F25EB4", "#FFE6F3"}
    };
    private int palette = 0;
    private LinearLayout content;
    private TextView logo;

    private int bg() { return Color.parseColor(PALETTES[palette][1]); }
    private int deep() { return Color.parseColor(PALETTES[palette][2]); }
    private int accent() { return Color.parseColor(PALETTES[palette][3]); }
    private int light() { return Color.parseColor(PALETTES[palette][4]); }
    private int textCol() { return Color.parseColor(PALETTES[palette][5]); }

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
    private GradientDrawable gradientBg() {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{bg(), deep(), bg()});
        return d;
    }
    private void setScreen(LinearLayout body) {
        ScrollView sv = new ScrollView(this);
        sv.setBackground(gradientBg()); sv.addView(body);
        sv.setFillViewport(true);
        setContentView(sv);
    }
    private LinearLayout card() {
        LinearLayout c = column();
        c.setBackground(cardBg(Color.argb(170, Color.red(deep()), Color.green(deep()), Color.blue(deep())), accent()));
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

    private void showSplash() {
        LinearLayout l = column(); l.setGravity(Gravity.CENTER);
        ImageView iv = logoView(220); l.addView(iv);
        TextView a = text("AUREX", 54, light(), true); a.setGravity(Gravity.CENTER);
        TextView b = text("L A U N C H E R", 18, textCol(), false); b.setGravity(Gravity.CENTER);
        TextView c = text("Made by KaizerSR", 15, textCol(), false); c.setGravity(Gravity.CENTER);
        l.addView(a); l.addView(b); l.addView(c);
        setScreen(l);
        l.postDelayed(this::showWelcome, 2200);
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

    private LinearLayout shell(String title) {
        LinearLayout root = column();
        LinearLayout top = row();
        top.addView(logoView(72)); logo = text("AUREX", 26, light(), true); top.addView(logo);
        TextView spacer = text("", 14, textCol(), false);
        spacer.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
        top.addView(spacer);
        MinecraftAccount acc = AccountsManager.INSTANCE.getCurrentAccount();
        top.addView(btn(acc != null ? acc.username : "No account", false, v -> showAccounts()));
        top.addView(btn("Palettes", false, v -> showPaletteDialog()));
        top.addView(btn("QUIT", false, v -> finishAffinity()));
        root.addView(top);
        LinearLayout tabs = row();
        tabs.addView(btn("Home", title.equals("Home"), v -> showHome()));
        tabs.addView(btn("Instances", title.equals("Instances"), v -> showInstances()));
        tabs.addView(btn("Accounts", title.equals("Accounts"), v -> showAccounts()));
        tabs.addView(btn("Settings", title.equals("Settings"), v -> showSettings()));
        tabs.addView(btn("About", title.equals("About"), v -> showAbout()));
        root.addView(tabs);
        root.addView(text(title, 30, textCol(), true));
        content = column(); root.addView(content);
        setScreen(root);
        return content;
    }

    private void showHome() {
        LinearLayout c = shell("Home");
        MinecraftAccount acc = AccountsManager.INSTANCE.getCurrentAccount();
        Version v = VersionsManager.INSTANCE.getCurrentVersion();
        LinearLayout hero = card();
        hero.addView(text("Hello, " + (acc != null ? acc.username : "KaizerSR"), 28, textCol(), true));
        hero.addView(text("Ready to play Minecraft Java 1.21.11 with Fabric.", 16, textCol(), false));
        c.addView(hero);
        LinearLayout bar = card();
        bar.addView(text("INSTANCE", 13, light(), true));
        bar.addView(text(v != null ? v.getVersionName() : "No instance yet", 22, textCol(), true));
        LinearLayout barRow = row();
        barRow.addView(btn("Change instance", false, view -> showInstances()));
        barRow.addView(btn("Create 1.21.11", false, view -> createInstance("1.21.11")));
        bar.addView(barRow);
        c.addView(bar);
        LinearLayout playCard = card();
        playCard.addView(text("PLAY", 13, light(), true));
        Button play = btn("PLAY  " + (v != null ? v.getVersionName() : ""), true, view -> play());
        play.setTextSize(26);
        play.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        playCard.addView(play);
        playCard.addView(text("Launches directly into the game. First launch downloads the game files.", 14, textCol(), false));
        c.addView(playCard);
        LinearLayout stats = row();
        int ram = 2048; try { ram = AllSettings.getRamAllocation().getValue().getValue(); } catch (Exception ignored) {}
        String[] cards = {"Renderer\n" + AllSettings.getRenderer().getValue(), "RAM\n" + ram + " MB",
            "Palette\n" + PALETTES[palette][0], "Account\n" + (acc != null ? acc.username : "Local")};
        for (String t : cards) {
            LinearLayout sc = card();
            sc.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
            sc.addView(text(t, 16, textCol(), true));
            stats.addView(sc);
        }
        c.addView(stats);
    }

    private void ensureAccount() {
        AccountsManager.INSTANCE.reload();
        if (AccountsManager.INSTANCE.getAllAccounts().isEmpty()) {
            MinecraftAccount a = new MinecraftAccount();
            a.username = "KaizerSR";
            a.accountType = AccountType.LOCAL.getType();
            try { a.save(); } catch (Exception ignored) {}
            AccountsManager.INSTANCE.reload();
        }
        MinecraftAccount cur = AccountsManager.INSTANCE.getCurrentAccount();
        if (cur != null) AccountsManager.INSTANCE.setCurrentAccount(cur);
    }

    private void play() {
        ensureAccount();
        Version v = VersionsManager.INSTANCE.getCurrentVersion();
        if (v == null) {
            Toast.makeText(this, "Create a 1.21.11 instance first", Toast.LENGTH_LONG).show();
            showInstances();
            return;
        }
        LaunchGame.preLaunch(this, v);
    }

    private void showInstances() {
        LinearLayout c = shell("Instances");
        VersionsManager.INSTANCE.refresh("AurexInstances", false);
        List<Version> versions = VersionsManager.INSTANCE.getVersions();
        if (versions.isEmpty()) c.addView(text("No instance yet", 17, textCol(), false));
        for (Version v : versions) {
            LinearLayout r = row();
            r.addView(text(v.getVersionName(), 18, textCol(), true));
            r.addView(btn("Select", false, view -> {
                VersionsManager.INSTANCE.saveCurrentVersion(v.getVersionName());
                Toast.makeText(this, "Selected: " + v.getVersionName(), Toast.LENGTH_SHORT).show();
                showHome();
            }));
            r.addView(btn("Delete", false, view -> new AlertDialog.Builder(this)
                .setTitle("Delete instance?")
                .setMessage(v.getVersionName())
                .setPositiveButton("Delete", (d, w) -> {
                    deleteRec(v.getVersionPath());
                    VersionsManager.INSTANCE.refresh("AurexDelete", false);
                    showInstances();
                })
                .setNegativeButton("Cancel", null).show()));
            c.addView(r);
        }
        c.addView(btn("Create 1.21.11 instance", true, view -> createInstance("1.21.11")));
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
            Toast.makeText(this, "Instance ready: " + name + " - press PLAY to download and launch", Toast.LENGTH_LONG).show();
            showHome();
        } catch (Exception e) {
            Toast.makeText(this, "Create failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    private void deleteRec(File f) {
        if (f == null || !f.exists()) return;
        File[] kids = f.listFiles();
        if (kids != null) for (File k : kids) deleteRec(k);
        f.delete();
    }

    private void showAccounts() {
        LinearLayout c = shell("Accounts");
        AccountsManager.INSTANCE.reload();
        List<MinecraftAccount> accounts = AccountsManager.INSTANCE.getAllAccounts();
        if (accounts.isEmpty()) c.addView(text("No account yet", 17, textCol(), false));
        for (MinecraftAccount a : accounts) {
            LinearLayout r = row();
            r.addView(text(a.username + " (" + a.accountType + ")", 18, textCol(), true));
            r.addView(btn("Use", false, view -> {
                AccountsManager.INSTANCE.setCurrentAccount(a);
                showHome();
            }));
            c.addView(r);
        }
        c.addView(btn("Add local account", true, view -> {
            EditText input = new EditText(this);
            input.setHint("Username");
            new AlertDialog.Builder(this).setTitle("Local account").setView(input)
                .setPositiveButton("Create", (d, w) -> {
                    String name = input.getText().toString().trim();
                    if (!name.matches("[A-Za-z0-9_]{3,16}")) {
                        Toast.makeText(this, "Username 3-16 letters/numbers/_", Toast.LENGTH_LONG).show();
                        return;
                    }
                    MinecraftAccount a = new MinecraftAccount();
                    a.username = name; a.accountType = AccountType.LOCAL.getType();
                    try { a.save(); } catch (Exception ignored) {}
                    AccountsManager.INSTANCE.reload();
                    AccountsManager.INSTANCE.setCurrentAccount(a);
                    showAccounts();
                })
                .setNegativeButton("Cancel", null).show();
        }));
        c.addView(text("Local accounts work offline. Microsoft and Ely.by sign-in will be added in a later beta.", 14, textCol(), false));
    }

    private void showSettings() {
        LinearLayout c = shell("Settings");
        c.addView(text("Renderer", 19, textCol(), true));
        LinearLayout r = row();
        String[][] renderers = {{"Holy GL4ES", "opengles2"}, {"Zink", "vulkan_zink"}, {"Freedreno", "freedreno"}};
        for (String[] ren : renderers) {
            r.addView(btn(ren[0], ren[1].equals(AllSettings.getRenderer().getValue()), view -> {
                AllSettings.getRenderer().put(ren[1]).save();
                try { Renderers.INSTANCE.setCurrentRenderer(this, ren[1], true); } catch (Exception ignored) {}
                showSettings();
            }));
        }
        c.addView(r);
        int ram = 2048;
        try { ram = AllSettings.getRamAllocation().getValue().getValue(); } catch (Exception ignored) {}
        TextView ramLabel = text("RAM: " + ram + " MB", 18, textCol(), true);
        c.addView(ramLabel);
        SeekBar seek = new SeekBar(this);
        seek.setMax(8192); seek.setProgress(ram);
        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean fromUser) {
                int v = Math.max(1024, p);
                ramLabel.setText("RAM: " + v + " MB");
                try { AllSettings.getRamAllocation().getValue().put(v).save(); } catch (Exception ignored) {}
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        c.addView(seek);
        c.addView(text("Java arguments", 19, textCol(), true));
        EditText args = new EditText(this);
        args.setText(AllSettings.getJavaArgs().getValue());
        args.setTextColor(textCol());
        c.addView(args);
        c.addView(btn("Save Java arguments", true, view -> {
            AllSettings.getJavaArgs().put(args.getText().toString()).save();
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
        }));
    }

    private void showPaletteDialog() {
        String[] names = new String[PALETTES.length];
        for (int i = 0; i < PALETTES.length; i++) names[i] = PALETTES[i][0];
        new AlertDialog.Builder(this).setTitle("Colour palette")
            .setSingleChoiceItems(names, palette, (d, which) -> {
                palette = which;
                getSharedPreferences("aurex", MODE_PRIVATE).edit().putInt("palette", which).apply();
                d.dismiss(); showHome();
            }).setNegativeButton("Cancel", null).show();
    }
    private void showPalettes() {
        LinearLayout c = shell("Palettes");
        for (int i = 0; i < PALETTES.length; i++) {
            final int idx = i;
            c.addView(btn(PALETTES[i][0], idx == palette, view -> {
                palette = idx;
                getSharedPreferences("aurex", MODE_PRIVATE).edit().putInt("palette", idx).apply();
                showPalettes();
            }));
        }
    }

    private void showAbout() {
        LinearLayout c = shell("About");
        c.addView(text("AUREX Launcher Beta v0.1\nMade by KaizerSR\n\nEngine credit: PojavLauncher and ZalithLauncher (GPLv3). Source stays open under GPLv3. UI and branding: AUREX.\n\nNot affiliated with Mojang or Microsoft. Minecraft is a trademark of Mojang Synergies AB.\n\nTarget 1.21.11 Fabric. Version 26 not supported on this engine yet.", 16, textCol(), false));
    }
}
