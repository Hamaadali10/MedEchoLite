async function downloadPDF() {
    const { jsPDF } = window.jspdf;

    // The report container
    const report = document.getElementById("reportArea");

    // Create high-resolution canvas
    const canvas = await html2canvas(report, {
        scale: 2,
        useCORS: true,
        scrollY: -window.scrollY
    });

    const imgData = canvas.toDataURL("image/png");

    // PDF setup
    const pdf = new jsPDF("p", "pt", "a4");

    const pdfWidth = pdf.internal.pageSize.getWidth();
    const pageHeight = pdf.internal.pageSize.getHeight();

    const imgWidth = pdfWidth;
    const imgHeight = canvas.height * (imgWidth / canvas.width);

    // Multi-page logic
    let heightLeft = imgHeight;
    let position = 0;

    pdf.addImage(imgData, "PNG", 0, position, imgWidth, imgHeight);
    heightLeft -= pageHeight;

    while (heightLeft > 0) {
        pdf.addPage();
        position = heightLeft - imgHeight;
        pdf.addImage(imgData, "PNG", 0, position, imgWidth, imgHeight);
        heightLeft -= pageHeight;
    }

    pdf.save("EchoReport.pdf");
}
