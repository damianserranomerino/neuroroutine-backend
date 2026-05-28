package com.neuroroutine.neuroroutine.service;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.neuroroutine.neuroroutine.model.*;
import com.neuroroutine.neuroroutine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InformeService {

    @Autowired
    private HijoRepository hijoRepository;

    @Autowired
    private HorarioMisionRepository horarioMisionRepository;

    @Autowired
    private ProgresoMisionRepository progresoMisionRepository;

    @Autowired
    private AnotacionRepository anotacionRepository;

    public byte[] generarInforme(Long hijoId) throws DocumentException {
        Optional<Hijo> optHijo = hijoRepository.findById(hijoId);
        if (!optHijo.isPresent()) {
            throw new RuntimeException("Hijo no encontrado");
        }
        Hijo hijo = optHijo.get();
        Usuario usuario = hijo.getUsuario();

        List<HorarioMision> horarios = horarioMisionRepository.findByHijoIdOrderByFechaAscOrdenAsc(hijoId);
        List<ProgresoMision> completadas = progresoMisionRepository.findByHijoIdAndCompletadoTrue(hijoId);
        List<Anotacion> anotaciones = anotacionRepository.findByHijoIdOrderByFechaDesc(hijoId);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, baos);
        document.open();

        Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD, new Color(52, 73, 94));
        Font subtitleFont = new Font(Font.HELVETICA, 14, Font.BOLD, new Color(52, 73, 94));
        Font normalFont = new Font(Font.HELVETICA, 11);
        Font boldFont = new Font(Font.HELVETICA, 11, Font.BOLD);

        document.add(new Paragraph("Neuroroutine - Informe del Paciente", titleFont));
        document.add(new Paragraph("Generado el: " + LocalDate.now(), normalFont));
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Datos del Paciente", subtitleFont));
        document.add(new Paragraph("Nombre: " + usuario.getNombre() + " " + (usuario.getApellidos() != null ? usuario.getApellidos() : ""), normalFont));
        document.add(new Paragraph("Avatar: " + (hijo.getNombreAvatar() != null ? hijo.getNombreAvatar() : "-"), normalFont));
        document.add(new Paragraph("Nivel: " + hijo.getNivel(), normalFont));
        document.add(new Paragraph("XP: " + hijo.getXpActual() + " / " + hijo.getXpSiguienteNivel(), normalFont));
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Misiones Asignadas", subtitleFont));
        if (horarios.isEmpty()) {
            document.add(new Paragraph("Sin misiones asignadas", normalFont));
        } else {
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.addCell(cell("Fecha", boldFont));
            table.addCell(cell("Misión", boldFont));
            table.addCell(cell("Horario", boldFont));
            table.addCell(cell("XP", boldFont));
            for (HorarioMision h : horarios) {
                table.addCell(cell(h.getFecha() != null ? h.getFecha().toString() : "-", normalFont));
                table.addCell(cell(h.getMision().getTitulo(), normalFont));
                table.addCell(cell(formatearHora(h.getHoraInicio()) + " - " + formatearHora(h.getHoraFin()), normalFont));
                table.addCell(cell(String.valueOf(h.getPuntos()), normalFont));
            }
            document.add(table);
        }
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Progreso - Misiones Completadas (" + completadas.size() + ")", subtitleFont));
        if (completadas.isEmpty()) {
            document.add(new Paragraph("Ninguna misión completada", normalFont));
        } else {
            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100);
            table.addCell(cell("Fecha", boldFont));
            table.addCell(cell("Misión", boldFont));
            table.addCell(cell("XP Ganado", boldFont));
            for (ProgresoMision p : completadas) {
                table.addCell(cell(p.getFecha() != null ? p.getFecha().toLocalDate().toString() : "-", normalFont));
                table.addCell(cell(p.getMision().getTitulo(), normalFont));
                table.addCell(cell(String.valueOf(p.getXpGanado()), normalFont));
            }
            document.add(table);
        }
        document.add(Chunk.NEWLINE);

        document.add(new Paragraph("Anotaciones del Psicólogo", subtitleFont));
        if (anotaciones.isEmpty()) {
            document.add(new Paragraph("Sin anotaciones", normalFont));
        } else {
            for (Anotacion a : anotaciones) {
                document.add(new Paragraph(a.getFecha() + " - " + a.getTexto(), normalFont));
            }
        }

        document.close();
        return baos.toByteArray();
    }

    private PdfPCell cell(String text, Font font) {
        PdfPCell c = new PdfPCell(new Phrase(text != null ? text : "", font));
        c.setPadding(5);
        return c;
    }

    private String formatearHora(java.time.LocalTime time) {
        return time != null ? time.toString() : "-";
    }
}
