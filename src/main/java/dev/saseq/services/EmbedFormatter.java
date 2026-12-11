package dev.saseq.services;

import net.dv8tion.jda.api.entities.MessageEmbed;

import java.util.List;

/**
 * Render a message's embeds as text, so bot and webhook messages that carry everything in embeds
 * (alerts, notifications) can be read.
 */
final class EmbedFormatter {

    private EmbedFormatter() {
    }

    /**
     * Append each embed's text parts to {@code sb}, indented below the message line. Append nothing for no embeds.
     */
    static void appendEmbeds(StringBuilder sb, List<MessageEmbed> embeds) {
        if (embeds.isEmpty()) {
            return;
        }
        sb.append("\n  Embeds:");
        for (MessageEmbed embed : embeds) {
            sb.append("\n    - Embed");
            if (embed.getColor() != null) {
                sb.append(String.format(" (color: #%06X)", embed.getColor().getRGB() & 0xFFFFFF));
            }
            sb.append(":");
            if (embed.getAuthor() != null && embed.getAuthor().getName() != null) {
                appendLine(sb, "Author", embed.getAuthor().getName());
            }
            appendLine(sb, "Title", embed.getTitle());
            appendLine(sb, "URL", embed.getUrl());
            appendLine(sb, "Description", embed.getDescription());
            for (MessageEmbed.Field field : embed.getFields()) {
                appendLine(sb, "Field " + field.getName(), field.getValue());
            }
            if (embed.getImage() != null) {
                appendLine(sb, "Image", embed.getImage().getUrl());
            }
            if (embed.getThumbnail() != null) {
                appendLine(sb, "Thumbnail", embed.getThumbnail().getUrl());
            }
            if (embed.getFooter() != null) {
                appendLine(sb, "Footer", embed.getFooter().getText());
            }
            if (embed.getTimestamp() != null) {
                appendLine(sb, "Timestamp", embed.getTimestamp().toString());
            }
        }
    }

    private static void appendLine(StringBuilder sb, String label, String value) {
        if (value == null || value.isBlank()) {
            return;
        }
        // Keep multi-line values inside the embed's indentation
        sb.append("\n      ").append(label).append(": ").append(value.replace("\n", "\n        "));
    }
}
