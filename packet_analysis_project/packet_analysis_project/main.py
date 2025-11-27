from scripts.analyze_ethernet import analyze_ethernet
from scripts.analyze_ip import analyze_ip
from scripts.analyze_tcp import analyze_tcp
from scripts.analyze_udp import analyze_udp

file_path = "captures/sample_capture.pcap"

print("=== Ethernet Analysis ===")
analyze_ethernet(file_path)

print("\n=== IP Analysis ===")
analyze_ip(file_path)

print("\n=== TCP Analysis ===")
analyze_tcp(file_path)

print("\n=== UDP Analysis ===")
analyze_udp(file_path)
