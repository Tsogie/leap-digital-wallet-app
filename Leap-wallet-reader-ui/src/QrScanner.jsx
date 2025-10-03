import { useState } from "react";
import { Html5QrcodeScanner } from "html5-qrcode";
import axios from "axios";
import jwtDecode from "jwt-decode";

const QrScanner = () => {
  const [scanning, setScanning] = useState(false);
  const [result, setResult] = useState(null);

  const startScanner = () => {
    setScanning(true);

    const scanner = new Html5QrcodeScanner(
      "reader",
      { fps: 10, qrbox: 250 },
      false
    );

    scanner.render(
      async (decodedText) => {
        setResult(decodedText);
        scanner.clear(); // stop camera
        setScanning(false);

        try {
          const decoded = jwtDecode(decodedText);
          console.log("Decoded JWT:", decoded);

          const response = await axios.post(
            "http://localhost:3000/api/qrcode/redeem",
            { token: decodedText, fare: 4.4 }
          );
          console.log("Backend response:", response.data);
        } catch (err) {
          console.error(err);
        }
      },
      (error) => {
        console.warn(error);
      }
    );
  };

  return (
    <div>
      <h2>Leaf Wallet QR Scanner</h2>
      {!scanning && <button onClick={startScanner}>Scan QR</button>}
      <div id="reader" style={{ width: "100%", marginTop: "20px" }}></div>
      {result && <p>Scanned QR: {result}</p>}
    </div>
  );
};

export default QrScanner;
