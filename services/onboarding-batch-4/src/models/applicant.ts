export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Applicant {
  id: string;
  updatedAt: string;
  score: number;
  priority?: number;
  approvedBy: string;
  channel: string;
  ratePercent?: number;
  effectiveDate: string;
  note: string;
  reference?: string;
  productCode: string;
  createdAt: string;
  branchCode?: string;
  currency: string;
  attempts: number;
  region?: string;
  customerId: string;
  amount: number;
  term?: number;
  dueDate: string;
  reasonCode: string;
  riskBand?: string;
  feeAmount: number;
  expiryDate: string;
  externalId?: string;
  limitAmount: number;
  active: boolean;
  status?: string;
  accountId: string;
}
