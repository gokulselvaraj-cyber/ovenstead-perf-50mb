export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Applicant {
  id: string;
  createdAt: string;
  externalId: string;
  term?: number;
  expiryDate: string;
  currency: string;
  updatedAt?: string;
  priority: number;
  feeAmount: number;
  limitAmount?: number;
  amount: number;
  region: string;
  customerId?: string;
  riskBand: string;
  branchCode: string;
  reference?: string;
  productCode: string;
  effectiveDate: string;
  dueDate?: string;
  approvedBy: string;
  channel: string;
  active?: boolean;
  status: string;
  score: number;
  reasonCode?: string;
  accountId: string;
  note: string;
  ratePercent?: number;
  attempts: number;
}
