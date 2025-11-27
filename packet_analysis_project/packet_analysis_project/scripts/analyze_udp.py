from scapy.all import rdpcap, UDP

def analyze_udp(file_path):
    packets = rdpcap(file_path)
    
    for i, pkt in enumerate(packets[:5]):
        if UDP in pkt:
            udp = pkt[UDP]
            print(f"\nPacket {i+1}:")
            print(f"Source Port: {udp.sport}")
            print(f"Destination Port: {udp.dport}")
            print(f"Length: {udp.len}")

if __name__ == "__main__":
    analyze_udp("../captures/sample_capture.pcap")
