from scapy.all import rdpcap, IP

def analyze_ip(file_path):
    packets = rdpcap(file_path)
    
    for i, pkt in enumerate(packets[:5]):
        if IP in pkt:
            ip = pkt[IP]
            print(f"\nPacket {i+1}:")
            print(f"Source IP: {ip.src}")
            print(f"Destination IP: {ip.dst}")
            print(f"Protocol: {ip.proto}")
            print(f"TTL: {ip.ttl}")

if __name__ == "__main__":
    analyze_ip("../captures/sample_capture.pcap")
