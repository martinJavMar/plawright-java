package blass.academy.pages;

import blass.academy.utils.Config;
import blass.academy.utils.PageProvider;
import com.microsoft.playwright.Page;

import java.net.URI;

public class BasePage {
    protected final Page page;

    public BasePage() {
        this.page = PageProvider.getPage();
    }

    public void navigate(String path) {
        final var full = URI.create(Config.get("base.url")).resolve(path);
        PageProvider.getPage().navigate(full.toString());
    }
}
