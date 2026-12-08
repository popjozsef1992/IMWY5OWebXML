$(document).ready(function () {
    $("#load_data").click(function () {
        $.getJSON("orarend.json", function (data) {
            const orarend = data.orarend ?? {};
            const telefonszamok = orarend.telefonszam ?? [];
            const orak = orarend.ora ?? [];

            $("#area").empty();

            if (telefonszamok.length > 0) {
                let listaHtml = "<b>Kapcsolat:</b><ul>";
                for (const tel of telefonszamok) {
                    listaHtml +=
                        "<li>" +
                        (tel.tipus ?? "Nincs megadva") +
                        ":&nbsp;" +
                        (tel.szam ?? "Nincs megadva") +
                        "</li>";
                }
                listaHtml += "</ul>";
                $("#area").append(listaHtml);
            }

            $("#area").append("<br><b>MI, PTI Órarend 2026</b><br><br>");

            for (const ora of orak) {
                const idopont = ora.idopont ?? {};

                $("#area").append(
                    "<b>Tárgy:</b>&nbsp;" + (ora.targy ?? "Nincs megadva") + "<br>" +
                    "<b>Időpont:</b><br>" +
                    "&nbsp;&nbsp;Nap:&nbsp;" + (idopont.nap ?? "Nincs megadva") + "<br>" +
                    "&nbsp;&nbsp;Tól:&nbsp;" + (idopont.tol ?? "-") +
                    "&nbsp;&nbsp;Ig:&nbsp;" + (idopont.ig ?? "-") + "<br>" +
                    "<b>Helyszín:</b>&nbsp;" + (ora.helyszin ?? "Nincs megadva") + "<br>" +
                    "<b>Oktató:</b>&nbsp;" + (ora.oktato ?? "Nincs megadva") + "<br>" +
                    "<b>Szak:</b>&nbsp;" + (ora.szak ?? "Nincs megadva") + "<br>" +
                    "<b>Típus:</b>&nbsp;" + (ora.tipus ?? "Nincs megadva") + "<br><br>"
                );
            }
        }).fail(function (jqXHR, textStatus, errorThrown) {
            $("#area").html(
                "<p style='color:red;'>Hiba az <b>orarend.json</b> betöltésekor: " +
                textStatus + (errorThrown ? " (" + errorThrown + ")" : "") + "</p>"
            );
        });
    });
});