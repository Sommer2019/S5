import os
import socket
from flask import Flask, jsonify

app = Flask(__name__)

# Version für das Rolling-Update-Demo (später auf "V2" ändern)
APP_VERSION = "V1"

@app.route("/")
def index():
    return f"""
    <html>
        <body style="font-family: Arial, sans-serif; margin: 40px;">
            <h1>AWS Elastic Beanstalk – EKS Cluster Mode Demo</h1>
            <p><strong>App-Version:</strong> {APP_VERSION}</p>
            <p><strong>Kubernetes Pod (Hostname):</strong> {socket.gethostname()}</p>
            <p><strong>Pod IP-Adresse:</strong> {socket.gethostbyname(socket.gethostname())}</p>
        </body>
    </html>
    """

# Wichtig für Kubernetes Health-Checks
@app.route("/health")
def health():
    return jsonify(status="ok", version=APP_VERSION), 200

if __name__ == "__main__":
    port = int(os.environ.get("PORT", 8080))
    app.run(host="0.0.0.0", port=port)
