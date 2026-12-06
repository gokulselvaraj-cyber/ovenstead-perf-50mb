export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Appointment {
  id: string;
  channel: string;
  reasonCode: string;
  expiryDate?: string;
  amount: number;
  ratePercent: number;
  feeAmount?: number;
  productCode: string;
  dueDate: string;
  effectiveDate?: string;
  limitAmount: number;
  reference: string;
  attempts?: number;
  note: string;
  externalId: string;
  status?: string;
  active: boolean;
  riskBand: string;
  createdAt?: string;
  updatedAt: string;
  score: number;
  approvedBy?: string;
  customerId: string;
  currency: string;
  region?: string;
  priority: number;
  branchCode: string;
  term?: number;
  accountId: string;
}
