export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Appointment {
  id: string;
  customerId: string;
  amount: number;
  ratePercent?: number;
  channel: string;
  term: number;
  attempts?: number;
  status: string;
  reference: string;
  reasonCode?: string;
  feeAmount: number;
  createdAt: string;
  currency?: string;
  dueDate: string;
  expiryDate: string;
  effectiveDate?: string;
  limitAmount: number;
  riskBand: string;
  productCode?: string;
  region: string;
  branchCode: string;
  updatedAt?: string;
  priority: number;
  active: boolean;
  accountId?: string;
  note: string;
  externalId: string;
  score?: number;
  approvedBy: string;
}
