package com.travelcounselor.core.models;

import com.adobe.cq.export.json.ComponentExporter;

import java.util.List;

public interface Footer extends ComponentExporter {
    String getFooterImg();
    String getCopyrightDisclaimer();
    List<LinkItem> getLinks();
    List<NetworkLinkItem> getNetworkLinks();
}