"use client";

import { useState } from "react";
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Textarea } from "@/components/ui/textarea";
import { Badge } from "@/components/ui/badge";
import { 
  Shield, 
  Lock, 
  Eye, 
  Key, 
  Users, 
  Camera, 
  Mic, 
  MapPin, 
  Bell,
  Check,
  X,
  Fingerprint,
  ScanFace,
  User,
  Calendar,
  AlertTriangle
} from "lucide-react";

// Mock data for installed apps
const installedApps = [
  { id: "1", name: "Messages", icon: "💬", category: "communication" },
  { id: "2", name: "Photos", icon: "📷", category: "media" },
  { id: "3", name: "Notes", icon: "📝", category: "productivity" },
  { id: "4", name: "Banking App", icon: "🏦", category: "finance" },
  { id: "5", name: "Social Media", icon: "📱", category: "social", adult: true },
  { id: "6", name: "Email", icon: "📧", category: "communication" },
  { id: "7", name: "Gaming Hub", icon: "🎮", category: "entertainment", adult: true },
  { id: "8", name: "News App", icon: "📰", category: "news" },
];

// Mock privacy settings data
const privacySettings = [
  { id: "location", name: "Location Services", status: "enabled", icon: MapPin },
  { id: "camera", name: "Camera Access", status: "enabled", icon: Camera },
  { id: "microphone", name: "Microphone Access", status: "disabled", icon: Mic },
  { id: "contacts", name: "Contacts Access", status: "enabled", icon: Users },
  { id: "notifications", name: "Notifications", status: "enabled", icon: Bell },
];

// Simple encryption function (for demo purposes only)
const simpleEncrypt = (text: string, key: string) => {
  return btoa(text + key);
};

const simpleDecrypt = (text: string, key: string) => {
  try {
    const decoded = atob(text);
    return decoded.slice(0, -key.length);
  } catch {
    return "Decryption failed - invalid input";
  }
};

export default function PrivacySecurityDashboard() {
  // App Lock states
  const [lockedApps, setLockedApps] = useState<string[]>(["2", "4"]);
  const [selectedApp, setSelectedApp] = useState<string | null>(null);
  const [authMethod, setAuthMethod] = useState<"password" | "fingerprint" | "face">("password");
  const [password, setPassword] = useState("");
  const [biometricSupported, setBiometricSupported] = useState(true);
  const [biometricEnrolled, setBiometricEnrolled] = useState(true);
  
  // Parental Control states
  const [ageRestricted, setAgeRestricted] = useState(true);
  const [userAge, setUserAge] = useState<number | null>(16);
  const [parentalPin, setParentalPin] = useState("");
  const [showAdultContent, setShowAdultContent] = useState(false);
  
  // Privacy Settings states
  const [settings] = useState(privacySettings);
  
  // Data Encryption states
  const [message, setMessage] = useState("");
  const [encryptionKey, setEncryptionKey] = useState("");
  const [encryptedMessage, setEncryptedMessage] = useState("");
  const [decryptedMessage, setDecryptedMessage] = useState("");

  // App Lock functions
  const toggleAppLock = (appId: string) => {
    if (lockedApps.includes(appId)) {
      setLockedApps(lockedApps.filter(id => id !== appId));
    } else {
      setLockedApps([...lockedApps, appId]);
    }
  };

  const unlockApp = (appId: string) => {
    setLockedApps(lockedApps.filter(id => id !== appId));
  };

  // Encryption functions
  const handleEncrypt = () => {
    if (!message || !encryptionKey) return;
    const encrypted = simpleEncrypt(message, encryptionKey);
    setEncryptedMessage(encrypted);
  };

  const handleDecrypt = () => {
    if (!encryptedMessage || !encryptionKey) return;
    const decrypted = simpleDecrypt(encryptedMessage, encryptionKey);
    setDecryptedMessage(decrypted);
  };

  // Biometric authentication simulation
  const handleBiometricAuth = () => {
    if (!biometricEnrolled) {
      alert("No biometric enrolled. Please set up biometric authentication in your device settings.");
      return;
    }
    
    // In a real app, this would trigger the native biometric prompt
    const success = Math.random() > 0.3; // 70% success rate for demo
    if (success) {
      alert("Biometric authentication successful!");
    } else {
      alert("Biometric authentication failed. Please try again.");
    }
  };

  // Parental control functions
  const verifyParentalPin = () => {
    // In a real app, this would check against a stored PIN
    if (parentalPin === "1234") {
      setShowAdultContent(true);
      return true;
    } else {
      alert("Incorrect PIN. Access denied.");
      return false;
    }
  };

  const handleAgeChange = (age: number | null) => {
    setUserAge(age);
    if (age !== null && age >= 18) {
      setAgeRestricted(false);
    } else {
      setAgeRestricted(true);
    }
  };

  // Filter apps based on age restrictions
  const filteredApps = ageRestricted 
    ? installedApps.filter(app => !app.adult) 
    : installedApps;

  const adultApps = installedApps.filter(app => app.adult);

  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-50 to-gray-100 p-4 md:p-8">
      <div className="mx-auto max-w-6xl">
        <header className="mb-8 text-center">
          <h1 className="text-3xl font-bold text-gray-800 md:text-4xl">Privacy & Security Dashboard</h1>
          <p className="mt-2 text-gray-600">Manage your device's privacy and security settings</p>
        </header>

        <div className="grid grid-cols-1 gap-6 md:grid-cols-2 lg:grid-cols-3">
          {/* App Lock Card */}
          <Card className="col-span-1 md:col-span-2 lg:col-span-1">
            <CardHeader>
              <CardTitle className="flex items-center gap-2">
                <Lock className="h-5 w-5 text-blue-500" />
                App Lock
              </CardTitle>
              <CardDescription>Protect your sensitive applications</CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              <div className="space-y-2">
                <h3 className="font-medium">Select Apps to Lock</h3>
                <div className="grid grid-cols-2 gap-2">
                  {filteredApps.map((app) => (
                    <div 
                      key={app.id}
                      className={`flex items-center gap-2 rounded-lg border p-3 cursor-pointer transition-colors ${
                        lockedApps.includes(app.id) 
                          ? "border-blue-500 bg-blue-50" 
                          : "border-gray-200 hover:bg-gray-50"
                      }`}
                      onClick={() => toggleAppLock(app.id)}
                    >
                      <span className="text-lg">{app.icon}</span>
                      <span className="text-sm">{app.name}</span>
                      {lockedApps.includes(app.id) && (
                        <Check className="ml-auto h-4 w-4 text-blue-500" />
                      )}
                    </div>
                  ))}
                </div>
              </div>

              {lockedApps.length > 0 && (
                <div className="space-y-2">
                  <h3 className="font-medium">Locked Apps</h3>
                  <div className="space-y-2">
                    {lockedApps.map((appId) => {
                      const app = filteredApps.find(a => a.id === appId);
                      return app ? (
                        <div 
                          key={app.id} 
                          className="flex items-center justify-between rounded-lg border border-gray-200 p-3"
                        >
                          <div className="flex items-center gap-2">
                            <span className="text-lg">{app.icon}</span>
                            <span>{app.name}</span>
                          </div>
                          <Button 
                            variant="ghost" 
                            size="sm"
                            onClick={() => unlockApp(app.id)}
                          >
                            <X className="h-4 w-4" />
                          </Button>
                        </div>
                      ) : null;
                    })}
                  </div>
                </div>
              )}

              <div className="pt-2">
                <Label>Authentication Method</Label>
                <div className="grid grid-cols-3 gap-2 mt-2">
                  <Button
                    variant={authMethod === "password" ? "default" : "outline"}
                    onClick={() => setAuthMethod("password")}
                    className="flex flex-col items-center gap-1 h-auto py-3"
                  >
                    <Key className="h-5 w-5" />
                    <span>Password</span>
                  </Button>
                  
                  <Button
                    variant={authMethod === "fingerprint" ? "default" : "outline"}
                    onClick={() => setAuthMethod("fingerprint")}
                    className="flex flex-col items-center gap-1 h-auto py-3"
                    disabled={!biometricSupported}
                  >
                    <Fingerprint className="h-5 w-5" />
                    <span>Fingerprint</span>
                  </Button>
                  
                  <Button
                    variant={authMethod === "face" ? "default" : "outline"}
                    onClick={() => setAuthMethod("face")}
                    className="flex flex-col items-center gap-1 h-auto py-3"
                    disabled={!biometricSupported}
                  >
                    <ScanFace className="h-5 w-5" />
                    <span>Face ID</span>
                  </Button>
                </div>
                
                {authMethod === "password" && (
                  <div className="mt-3">
                    <Label htmlFor="auth-password">Set Password</Label>
                    <Input
                      id="auth-password"
                      type="password"
                      value={password}
                      onChange={(e) => setPassword(e.target.value)}
                      placeholder="Enter your password"
                    />
                  </div>
                )}
                
                {(authMethod === "fingerprint" || authMethod === "face") && (
                  <div className="mt-3 p-3 bg-blue-50 rounded-lg border border-blue-100">
                    <div className="flex items-start gap-2">
                      <Shield className="h-5 w-5 text-blue-500 mt-0.5" />
                      <div>
                        <p className="text-sm font-medium text-blue-800">
                          {authMethod === "fingerprint" ? "Fingerprint" : "Face ID"} Authentication
                        </p>
                        <p className="text-xs text-blue-600 mt-1">
                          {biometricEnrolled 
                            ? `Tap to test ${authMethod === "fingerprint" ? "fingerprint" : "face"} authentication` 
                            : "No biometric enrolled. Set up in device settings."}
                        </p>
                      </div>
                    </div>
                    <Button 
                      onClick={handleBiometricAuth}
                      className="w-full mt-3"
                      disabled={!biometricEnrolled}
                    >
                      {biometricEnrolled 
                        ? `Test ${authMethod === "fingerprint" ? "Fingerprint" : "Face ID"}` 
                        : "Setup Required"}
                    </Button>
                  </div>
                )}
              </div>
            </CardContent>
          </Card>

          {/* Parental Control Card */}
          <Card className="col-span-1">
            <CardHeader>
              <CardTitle className="flex items-center gap-2">
                <User className="h-5 w-5 text-orange-500" />
                Parental Controls
              </CardTitle>
              <CardDescription>Manage age restrictions and content access</CardDescription>
            </CardHeader>
            <CardContent className="space-y-4">
              <div className="space-y-3">
                <div className="flex items-center justify-between">
                  <Label>User Age</Label>
                  <div className="flex items-center gap-2">
                    <Input
                      type="number"
                      value={userAge || ""}
                      onChange={(e) => handleAgeChange(e.target.value ? parseInt(e.target.value) : null)}
                      className="w-20"
                      min="1"
                      max="120"
                    />
                    <span>years</span>
                  </div>
                </div>
                
                <div className="flex items-center justify-between">
                  <span>Age Restriction</span>
                  <Badge variant={ageRestricted ? "destructive" : "default"}>
                    {ageRestricted ? "Active" : "Disabled"}
                  </Badge>
                </div>
                
                {ageRestricted && (
                  <div className="p-3 bg-orange-50 rounded-lg border border-orange-100">
                    <div className="flex items-start gap-2">
                      <AlertTriangle className="h-5 w-5 text-orange-500 mt-0.5" />
                      <div>
                        <p className="text-sm font-medium text-orange-800">
                          Content Restricted
                        </p>
                        <p className="text-xs text-orange-600 mt-1">
                          {adultApps.length} adult apps blocked
                        </p>
                      </div>
                    </div>
                  </div>
                )}
              </div>
              
              {ageRestricted && adultApps.length > 0 && (
                <div className="space-y-2">
                  <h3 className="font-medium">Blocked Adult Apps</h3>
                  <div className="space-y-2 max-h-40 overflow-y-auto">
                    {adultApps.map((app) => (
                      <div 
                        key={app.id} 
                        className="flex items-center gap-2 rounded-lg border border-gray-200 p-2 bg-gray-50"
                      >
                        <span className="text-lg">{app.icon}</span>
                        <span className="text-sm">{app.name}</span>
                        <Lock className="ml-auto h-4 w-4 text-gray-400" />
                      </div>
                    ))}
                  </div>
                  
                  <div className="pt-2">
                    <Label htmlFor="parental-pin">Parental PIN</Label>
                    <div className="flex gap-2 mt-1">
                      <Input
                        id="parental-pin"
                        type="password"
                        value={parentalPin}
                        onChange={(e) => setParentalPin(e.target.value)}
                        placeholder="Enter PIN to access"
                        className="flex-1"
                      />
                      <Button 
                        onClick={verifyParentalPin}
                        variant="outline"
                      >
                        Unlock
                      </Button>
                    </div>
                    {showAdultContent && (
                      <p className="text-xs text-green-600 mt-1">
                        Adult content access granted
                      </p>
                    )}
                  </div>
                </div>
              )}
              
              <Button 
                variant="outline" 
                className="w-full"
                onClick={() => {
                  setAgeRestricted(!ageRestricted);
                  if (!ageRestricted) {
                    setShowAdultContent(false);
                  }
                }}
              >
                {ageRestricted ? "Disable Age Restrictions" : "Enable Age Restrictions"}
              </Button>
            </CardContent>
          </Card>

          {/* Privacy Settings Card */}
          <Card className="col-span-1">
            <CardHeader>
              <CardTitle className="flex items-center gap-2">
                <Eye className="h-5 w-5 text-green-500" />
                Privacy Settings
              </CardTitle>
              <CardDescription>Overview of your device's privacy settings</CardDescription>
            </CardHeader>
            <CardContent>
              <div className="space-y-3">
                {settings.map((setting) => {
                  const Icon = setting.icon;
                  return (
                    <div 
                      key={setting.id} 
                      className="flex items-center justify-between rounded-lg border border-gray-200 p-3"
                    >
                      <div className="flex items-center gap-3">
                        <div className={`p-2 rounded-lg ${
                          setting.status === "enabled" 
                            ? "bg-green-100 text-green-600" 
                            : "bg-gray-100 text-gray-500"
                        }`}>
                          <Icon className="h-4 w-4" />
                        </div>
                        <span>{setting.name}</span>
                      </div>
                      <Badge 
                        variant={setting.status === "enabled" ? "default" : "secondary"}
                        className={
                          setting.status === "enabled" 
                            ? "bg-green-100 text-green-800 hover:bg-green-100" 
                            : "bg-gray-100 text-gray-800 hover:bg-gray-100"
                        }
                      >
                        {setting.status === "enabled" ? "Enabled" : "Disabled"}
                      </Badge>
                    </div>
                  );
                })}
              </div>
              
              <Button className="mt-4 w-full" variant="outline">
                Manage All Settings
              </Button>
            </CardContent>
          </Card>

          {/* Data Encryption Card */}
          <Card className="col-span-1 md:col-span-2 lg:col-span-2">
            <CardHeader>
              <CardTitle className="flex items-center gap-2">
                <Key className="h-5 w-5 text-purple-500" />
                Data Encryption
              </CardTitle>
              <CardDescription>Encrypt and decrypt sensitive messages</CardDescription>
            </CardHeader>
            <CardContent className="grid grid-cols-1 gap-6 md:grid-cols-2">
              <div className="space-y-4">
                <div>
                  <Label htmlFor="message">Message to Encrypt</Label>
                  <Textarea
                    id="message"
                    value={message}
                    onChange={(e) => setMessage(e.target.value)}
                    placeholder="Enter your message here..."
                    className="mt-1 min-h-[120px]"
                  />
                </div>
                
                <div>
                  <Label htmlFor="encryption-key">Encryption Key</Label>
                  <Input
                    id="encryption-key"
                    type="password"
                    value={encryptionKey}
                    onChange={(e) => setEncryptionKey(e.target.value)}
                    placeholder="Enter encryption key"
                    className="mt-1"
                  />
                </div>
                
                <div className="flex gap-2">
                  <Button 
                    onClick={handleEncrypt}
                    className="flex-1"
                    disabled={!message || !encryptionKey}
                  >
                    Encrypt Message
                  </Button>
                  <Button 
                    variant="outline" 
                    onClick={() => {
                      setMessage("");
                      setEncryptedMessage("");
                      setDecryptedMessage("");
                    }}
                  >
                    Clear
                  </Button>
                </div>
              </div>
              
              <div className="space-y-4">
                <div>
                  <Label htmlFor="encrypted-message">Encrypted Message</Label>
                  <Textarea
                    id="encrypted-message"
                    value={encryptedMessage}
                    readOnly
                    placeholder="Encrypted message will appear here..."
                    className="mt-1 min-h-[120px] font-mono text-sm bg-gray-50"
                  />
                </div>
                
                <div>
                  <Label htmlFor="decrypted-message">Decrypted Message</Label>
                  <Textarea
                    id="decrypted-message"
                    value={decryptedMessage}
                    readOnly
                    placeholder="Decrypted message will appear here..."
                    className="mt-1 min-h-[120px] bg-gray-50"
                  />
                </div>
                
                <Button 
                  onClick={handleDecrypt}
                  className="w-full"
                  disabled={!encryptedMessage || !encryptionKey}
                >
                  Decrypt Message
                </Button>
              </div>
            </CardContent>
          </Card>
        </div>

        <footer className="mt-8 text-center text-sm text-gray-500">
          <p>Your privacy is protected. All data is processed locally on your device.</p>
        </footer>
      </div>
    </div>
  );
}