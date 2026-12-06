export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Appointment {
  id: string;
  active: boolean;
  customerId: string;
  accountId?: string;
  ratePercent: number;
  productCode: string;
  priority?: number;
  externalId: string;
  limitAmount: number;
  expiryDate?: string;
  createdAt: string;
  feeAmount: number;
  dueDate?: string;
  channel: string;
  updatedAt: string;
  reference?: string;
  term: number;
  branchCode: string;
  region?: string;
  effectiveDate: string;
  riskBand: string;
  amount?: number;
  attempts: number;
  reasonCode: string;
  note?: string;
  currency: string;
  score: number;
  status?: string;
  approvedBy: string;
}
